package com.facebook.ffmpeg;

import java.nio.ByteBuffer;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C117345fP;

/* loaded from: classes10.dex */
public class FFMpegMediaDemuxer {
    public final C117345fP mFFMpegLib;
    public boolean mIsInitialized;
    public long mNativeContext;
    public final Options mOptions;
    public final String mPath;

    public class Options {
        public boolean ensureSafeFileNames = false;
        public boolean autoConvertPacketData = false;
    }

    public FFMpegMediaDemuxer(C117345fP c117345fP, String str) {
        this(c117345fP, str, null);
    }

    private native boolean nativeAdvance();

    private native void nativeFinalize();

    private native long nativeGetSampleDuration();

    private native int nativeGetSampleFlags();

    private native long nativeGetSampleTime();

    private native int nativeGetSampleTrackIndex();

    private native int nativeGetTrackCount();

    private native FFMpegMediaFormat nativeGetTrackFormat(int i);

    private native void nativeInit(String str, Options options);

    private native int nativeReadSampleData(ByteBuffer byteBuffer, int i);

    private native void nativeRelease();

    private native void nativeSeekTo(int i, long j, int i2);

    private native void nativeSelectTrack(int i);

    private native void nativeUnselectTrack(int i);

    public boolean advance() {
        return nativeAdvance();
    }

    public void finalize() {
        int iA03 = C0DX.A03(2144027563);
        nativeFinalize();
        C0DX.A09(-23450213, iA03);
    }

    public long getSampleDuration() {
        return nativeGetSampleDuration();
    }

    public int getSampleFlags() {
        return nativeGetSampleFlags();
    }

    public long getSampleTime() {
        return nativeGetSampleTime();
    }

    public int getSampleTrackIndex() {
        return nativeGetSampleTrackIndex();
    }

    public int getTrackCount() {
        return nativeGetTrackCount();
    }

    public FFMpegMediaFormat getTrackFormat(int i) {
        return nativeGetTrackFormat(i);
    }

    public FFMpegMediaDemuxer initialize() {
        this.mFFMpegLib.A00();
        nativeInit(this.mPath, this.mOptions);
        this.mIsInitialized = true;
        return this;
    }

    public int readSampleData(ByteBuffer byteBuffer, int i) {
        C0CO.A02(byteBuffer);
        return nativeReadSampleData(byteBuffer, 0);
    }

    public void release() {
        if (this.mIsInitialized) {
            nativeRelease();
            this.mIsInitialized = false;
        }
    }

    public void seekTo(int i, long j, int i2) {
        nativeSeekTo(i, j, i2);
    }

    public void selectTrack(int i) {
        nativeSelectTrack(i);
    }

    public FFMpegMediaDemuxer(C117345fP c117345fP, String str, Options options) {
        this.mFFMpegLib = c117345fP;
        this.mPath = str;
        this.mOptions = options;
    }
}
