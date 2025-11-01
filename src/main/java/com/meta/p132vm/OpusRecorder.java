package com.meta.p132vm;

import java.io.Closeable;
import p000X.C0DX;

/* loaded from: classes10.dex */
public class OpusRecorder implements Closeable {
    public long nativeHandle;

    public OpusRecorder(String str, OpusRecorderConfig opusRecorderConfig) {
        allocateNative(str, opusRecorderConfig);
    }

    private native void allocateNative(String str, OpusRecorderConfig opusRecorderConfig);

    private native void freeNative();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        freeNative();
    }

    public void finalize() {
        int iA03 = C0DX.A03(2061257772);
        if (this.nativeHandle != 0) {
            freeNative();
        }
        C0DX.A09(-1089532991, iA03);
    }

    public native int getMaxAmplitude();

    public native boolean isRecording();

    public native void pause();

    public native void prepare();

    public native void start();

    public native void stop();

    public native void trim(String str, int i, int i2);
}
