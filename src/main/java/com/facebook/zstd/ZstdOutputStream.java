package com.facebook.zstd;

import com.facebook.jni.HybridData;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p000X.AbstractC12490a9;
import p000X.AnonymousClass002;
import p000X.C11430Uh;
import p000X.C17950lL;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class ZstdOutputStream extends AbstractC12490a9 {
    public static final C11430Uh Companion = new C11430Uh();
    public final int bufferSize;
    public final byte[] inBuf;
    public final HybridData mHybridData;
    public final byte[] outBuf;

    private final native boolean canWrite();

    public static final native HybridData initHybrid(int i, int i2);

    private final native int nativeRead(byte[] bArr, int i, boolean z);

    private final native void nativeWrite(byte[] bArr, int i);

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        while (true) {
            int iNativeRead = nativeRead(this.outBuf, this.bufferSize, true);
            if (iNativeRead > 0) {
                ((FilterOutputStream) this).out.write(this.outBuf, 0, iNativeRead);
            } else if (iNativeRead == -1) {
                super.close();
                return;
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        C24750yX.A0G(bArr, 0);
        if (i < 0 || i2 < 0 || (i3 = i + i2) < 0 || bArr.length - i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        while (i < i3) {
            int iMin = (int) Math.min(this.bufferSize, i3 - i);
            System.arraycopy(bArr, i, this.inBuf, 0, iMin);
            byte[] bArr2 = this.inBuf;
            while (!canWrite()) {
                int iNativeRead = nativeRead(this.outBuf, this.bufferSize, false);
                if (iNativeRead > 0) {
                    ((FilterOutputStream) this).out.write(this.outBuf, 0, iNativeRead);
                }
            }
            nativeWrite(bArr2, iMin);
            i += this.bufferSize;
        }
    }

    static {
        C17950lL.loadLibrary("zstdencoder");
    }

    public ZstdOutputStream(OutputStream outputStream, int i, int i2) {
        super(outputStream);
        this.bufferSize = i;
        this.outBuf = new byte[i];
        this.inBuf = new byte[i];
        this.mHybridData = initHybrid(i, i2);
    }

    public ZstdOutputStream(OutputStream outputStream) {
        this(outputStream, 4096, 13);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        AnonymousClass002.A0F(this, i);
    }
}
