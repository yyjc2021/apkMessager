package com.facebook.imagepipeline.memory;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p000X.AbstractC10760Rg;
import p000X.AbstractC54242bO;
import p000X.AnonymousClass001;
import p000X.C0CO;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C17950lL;
import p000X.C18N;
import p000X.C4JE;

/* loaded from: classes2.dex */
public class NativeMemoryChunk implements Closeable, C4JE {
    public boolean mIsClosed;
    public final long mNativePtr;
    public final int mSize;

    static {
        C17950lL.loadLibrary("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        C0CO.A01(Boolean.valueOf(i > 0));
        this.mSize = i;
        this.mNativePtr = nativeAllocate(i);
        this.mIsClosed = false;
    }

    private void doCopy(int i, C4JE c4je, int i2, int i3) {
        if (!(c4je instanceof NativeMemoryChunk)) {
            throw AnonymousClass001.A0L("Cannot copy two incompatible MemoryChunks");
        }
        C0CO.A04(!isClosed());
        C0CO.A04(!c4je.isClosed());
        AbstractC54242bO.A00(0, c4je.getSize(), 0, i3, this.mSize);
        nativeMemcpy(c4je.getNativePtr(), this.mNativePtr, i3);
    }

    public static native long nativeAllocate(int i);

    public static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    public static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    public static native void nativeFree(long j);

    public static native void nativeMemcpy(long j, long j2, int i);

    public static native byte nativeReadByte(long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable, p000X.C4JE
    public synchronized void close() {
        if (!this.mIsClosed) {
            this.mIsClosed = true;
            nativeFree(this.mNativePtr);
        }
    }

    @Override // p000X.C4JE
    public void copy(int i, C4JE c4je, int i2, int i3) {
        C0CO.A02(c4je);
        long uniqueId = c4je.getUniqueId();
        long j = this.mNativePtr;
        if (uniqueId == j) {
            Log.w("NativeMemoryChunk", AbstractC10760Rg.A13("Copying from NativeMemoryChunk ", Integer.toHexString(System.identityHashCode(this)), " to NativeMemoryChunk ", Integer.toHexString(System.identityHashCode(c4je)), " which share the same address ", Long.toHexString(j)));
            C18N.A1T(false);
            throw C0RU.createAndThrow();
        }
        if (uniqueId < j) {
            synchronized (c4je) {
                synchronized (this) {
                    doCopy(0, c4je, 0, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (c4je) {
                    doCopy(0, c4je, 0, i3);
                }
            }
        }
    }

    public void finalize() {
        int i;
        int iA03 = C0DX.A03(-2103824331);
        if (isClosed()) {
            i = 357646775;
        } else {
            Log.w("NativeMemoryChunk", AbstractC10760Rg.A0k("finalize: Chunk ", Integer.toHexString(System.identityHashCode(this)), " still active. "));
            try {
                close();
                i = -1572855896;
            } catch (Throwable th) {
                C0DX.A09(1541628182, iA03);
                throw th;
            }
        }
        C0DX.A09(i, iA03);
    }

    @Override // p000X.C4JE
    public ByteBuffer getByteBuffer() {
        return null;
    }

    @Override // p000X.C4JE
    public long getNativePtr() {
        return this.mNativePtr;
    }

    @Override // p000X.C4JE
    public int getSize() {
        return this.mSize;
    }

    @Override // p000X.C4JE
    public long getUniqueId() {
        return this.mNativePtr;
    }

    @Override // p000X.C4JE
    public synchronized boolean isClosed() {
        return this.mIsClosed;
    }

    @Override // p000X.C4JE
    public synchronized byte read(int i) {
        C0CO.A04(!isClosed());
        C0CO.A01(Boolean.valueOf(i >= 0));
        C0CO.A01(Boolean.valueOf(i < this.mSize));
        return nativeReadByte(this.mNativePtr + i);
    }

    @Override // p000X.C4JE
    public synchronized int write(int i, byte[] bArr, int i2, int i3) {
        int iMin;
        C0CO.A02(bArr);
        C0CO.A04(!isClosed());
        int i4 = this.mSize;
        iMin = Math.min(Math.max(0, i4 - i), i3);
        AbstractC54242bO.A00(i, bArr.length, i2, iMin, i4);
        nativeCopyFromByteArray(this.mNativePtr + i, bArr, i2, iMin);
        return iMin;
    }

    public NativeMemoryChunk() {
        this.mSize = 0;
        this.mNativePtr = 0L;
        this.mIsClosed = true;
    }

    @Override // p000X.C4JE
    public synchronized int read(int i, byte[] bArr, int i2, int i3) {
        int iMin;
        C0CO.A02(bArr);
        C0CO.A04(!isClosed());
        int i4 = this.mSize;
        iMin = Math.min(Math.max(0, i4 - i), i3);
        AbstractC54242bO.A00(i, bArr.length, i2, iMin, i4);
        nativeCopyToByteArray(this.mNativePtr + i, bArr, i2, iMin);
        return iMin;
    }
}
