package com.facebook.superpack;

import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class SuperpackArchive implements Iterator, Closeable {
    public static final String TAG;
    public int mDecompressedFiles = 0;
    public long mPtr;

    public static native void appendAnonNative(long j, long j2);

    public static native void appendNative(long j, long j2);

    public static native void closeNative(long j);

    public static native long createNative();

    public static native long extractNextNative(long j, String[] strArr);

    public static native long getThreadNumOption(int i);

    public static native boolean isEmptyNative(long j);

    public static native long[] nextMemfdNative(long j, String str);

    public static native long nextNative(long j);

    public static native long readNative(InputStream inputStream, String str, long j);

    public static native long readNative(String str, String str2, long j);

    public static native void setPackingOptionsNative(long j, boolean z, boolean z2);

    public static native void setStorageNative(long j, String str, int i);

    public static native void writeNative(long j, OutputStream outputStream);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        long j = this.mPtr;
        if (j == 0) {
            throw new IllegalStateException();
        }
        closeNative(j);
        this.mPtr = 0L;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean zIsEmptyNative;
        synchronized (this) {
            long j = this.mPtr;
            if (j == 0) {
                throw new IllegalStateException();
            }
            zIsEmptyNative = isEmptyNative(j);
        }
        return !zIsEmptyNative;
    }

    @Override // java.util.Iterator
    public synchronized SuperpackFile next() {
        long jNextNative;
        long j = this.mPtr;
        if (j == 0) {
            throw new IllegalStateException();
        }
        jNextNative = nextNative(j);
        if (jNextNative == 0) {
            throw AnonymousClass001.A14();
        }
        this.mDecompressedFiles++;
        return new SuperpackFile(jNextNative, -1);
    }

    static {
        C20050pB.loadLibrary("superpack-jni");
        TAG = "SuperpackArchive";
    }

    public static SuperpackArchive read(InputStream inputStream, String str) {
        if (inputStream != null) {
            return new SuperpackArchive(readNative(inputStream, str, 0L), null);
        }
        throw new NullPointerException();
    }

    public SuperpackArchive(long j, String[] strArr) {
        if (j == 0) {
            throw new IllegalArgumentException();
        }
        this.mPtr = j;
    }

    public void finalize() {
        int iA03 = C0DX.A03(1818645622);
        long j = this.mPtr;
        if (j == 0) {
            C0DX.A09(-1684098993, iA03);
            return;
        }
        closeNative(j);
        this.mPtr = 0L;
        IllegalStateException illegalStateException = new IllegalStateException();
        C0DX.A09(1146585758, iA03);
        throw illegalStateException;
    }
}
