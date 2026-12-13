package com.thor5.gallery;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;

import java.io.FileDescriptor;
import java.nio.ByteBuffer;

/**
 * Saves the live stream to an MP4 exactly as the scope sends it (no re-encoding), so recording
 * costs almost no battery. Video is H.264 access units, audio is raw AAC frames.
 * Only ever used from the live-stream thread.
 */
class Recorder {
    final MediaMuxer mux;
    final int vTrack, aTrack;
    final MediaCodec.BufferInfo bi = new MediaCodec.BufferInfo();
    long v0 = -1, vLast, vPrevRaw, vWrap;
    long a0 = -1, aBase, aPrevRaw, aWrap;
    final int aRate;
    long frames;

    Recorder(FileDescriptor fd, int w, int h, byte[] sps, byte[] pps, byte[] aacConfig, int aRate, int aChannels) throws Exception {
        mux = new MediaMuxer(fd, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
        MediaFormat vf = MediaFormat.createVideoFormat("video/avc", w, h);
        vf.setByteBuffer("csd-0", ByteBuffer.wrap(LiveStream.join(LiveStream.START, sps)));
        vf.setByteBuffer("csd-1", ByteBuffer.wrap(LiveStream.join(LiveStream.START, pps)));
        vTrack = mux.addTrack(vf);
        int at = -1;
        if (aacConfig != null && aRate > 0) {
            MediaFormat af = MediaFormat.createAudioFormat("audio/mp4a-latm", aRate, aChannels);
            af.setByteBuffer("csd-0", ByteBuffer.wrap(aacConfig));
            at = mux.addTrack(af);
        }
        aTrack = at;
        this.aRate = aRate;
        mux.start();
    }

    /** RTP timestamps are 32 bits and roll over; keep counting upward. */
    static long unwrap(long raw, long prev, long[] wrap) {
        if (prev - raw > 0x80000000L) wrap[0] += 0x100000000L;
        return raw + wrap[0];
    }

    /** One picture (start-code separated units). The first one written must be a key frame. */
    void video(byte[] f, boolean key, long rtpTs) {
        if (v0 < 0) { if (!key) return; v0 = rtpTs; vPrevRaw = rtpTs; }
        long[] w = {vWrap};
        long t = unwrap(rtpTs, vPrevRaw, w);
        vWrap = w[0]; vPrevRaw = rtpTs;
        long us = Math.max(0, (t - v0) * 1000L / 90L);
        if (frames > 0 && us <= vLast) us = vLast + 1;
        vLast = us;
        bi.set(0, f.length, us, key ? MediaCodec.BUFFER_FLAG_KEY_FRAME : 0);
        mux.writeSampleData(vTrack, ByteBuffer.wrap(f), bi);
        frames++;
    }

    /** One AAC frame. Audio is lined up with the picture at the moment the first frame arrives. */
    void audio(byte[] p, int off, int len, long rtpTs) {
        if (aTrack < 0 || v0 < 0 || aRate <= 0) return;
        if (a0 < 0) { a0 = rtpTs; aPrevRaw = rtpTs; aBase = vLast; }
        long[] w = {aWrap};
        long t = unwrap(rtpTs, aPrevRaw, w);
        aWrap = w[0]; aPrevRaw = rtpTs;
        long us = aBase + Math.max(0, (t - a0) * 1000000L / aRate);
        bi.set(0, len, us, 0);
        mux.writeSampleData(aTrack, ByteBuffer.wrap(p, off, len).slice(), bi);
    }

    long lengthUs() { return vLast; }

    /** Returns true when the file holds at least one picture and is a playable MP4. */
    boolean finish() {
        boolean ok = frames > 0;
        try { mux.stop(); } catch (Exception e) { ok = false; }
        try { mux.release(); } catch (Exception ignored) {}
        return ok;
    }
}
