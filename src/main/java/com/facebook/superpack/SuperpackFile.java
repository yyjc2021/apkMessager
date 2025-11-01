package com.facebook.superpack;

import java.io.Closeable;
import java.io.InputStream;
import p000X.C0DX;
import p000X.C20050pB;

/* loaded from: classes.dex */
public final class SuperpackFile implements Closeable {
    public int mFd;
    public int mLength;
    public boolean mOwnsFilePtr;
    public long mPtr;

    public SuperpackFile(long j, int i) {
        if (j == 0) {
            throw new NullPointerException();
        }
        this.mPtr = j;
        this.mOwnsFilePtr = true;
        this.mLength = getLengthNative(j);
        this.mFd = -1;
    }

    public static native void closeMemfdNative(long j);

    public static native void closeNative(long j);

    public static native long createSuperpackFileNative(String str, InputStream inputStream);

    public static native long createSuperpackFileNative(String str, byte[] bArr);

    public static native int getLengthNative(long j);

    public static native String getNameNative(long j);

    public static native void readBytesNative(long j, int i, int i2, byte[] bArr, int i3);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        long j = this.mPtr;
        if (j == 0) {
            throw new IllegalStateException();
        }
        if (this.mFd >= 0) {
            closeMemfdNative(j);
        } else if (this.mOwnsFilePtr) {
            closeNative(j);
        }
        this.mPtr = 0L;
    }

    static {
        C20050pB.loadLibrary("superpack-jni");
    }

    public void finalize() {
        int iA03 = C0DX.A03(-2000321027);
        long j = this.mPtr;
        if (j == 0) {
            C0DX.A09(-158776507, iA03);
            return;
        }
        if (this.mOwnsFilePtr) {
            closeNative(j);
        }
        this.mPtr = 0L;
        IllegalStateException illegalStateException = new IllegalStateException();
        C0DX.A09(1774343014, iA03);
        throw illegalStateException;
    }
}
