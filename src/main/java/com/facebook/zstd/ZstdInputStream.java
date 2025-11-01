package com.facebook.zstd;

import com.facebook.jni.HybridData;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p000X.AnonymousClass001;
import p000X.C0X3;
import p000X.C17950lL;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class ZstdInputStream extends FilterInputStream {
    public static final C0X3 Companion = new C0X3();
    public final int bufferSize;
    public final byte[] inBuf;
    public final HybridData mHybridData;
    public final byte[] outBuf;
    public boolean sourceEOF;

    private final native boolean canWrite();

    public static final native HybridData initHybrid(int i);

    private final native int nativeRead(byte[] bArr, int i);

    private final native void nativeWrite(byte[] bArr, int i);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    @Override // java.io.FilterInputStream, java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        C24750yX.A0G(bArr, 0);
        if (i < 0 || i2 < 0 || (i3 = i + i2) < 0 || bArr.length - i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i4 = 0;
        while (true) {
            if (canWrite()) {
                int i5 = ((FilterInputStream) this).in.read(this.inBuf);
                if (i5 == -1) {
                    this.sourceEOF = true;
                } else {
                    nativeWrite(this.inBuf, i5);
                }
            }
            int iNativeRead = nativeRead(this.outBuf, (int) Math.min(this.bufferSize, i2 - i4));
            if (!this.sourceEOF) {
                System.arraycopy(this.outBuf, 0, bArr, i + i4, iNativeRead);
                i4 += iNativeRead;
                if (i4 >= i2) {
                    break;
                }
            } else {
                if (iNativeRead == 0) {
                    throw AnonymousClass001.A0H("Unexpected end of ZSTD stream");
                }
                if (iNativeRead == -1) {
                    if (i4 == 0) {
                        return -1;
                    }
                }
            }
        }
        return i4;
    }

    static {
        C17950lL.loadLibrary("zstddecoder");
    }

    public ZstdInputStream(InputStream inputStream, int i) {
        super(inputStream);
        this.bufferSize = 4096;
        this.inBuf = new byte[4096];
        this.outBuf = new byte[4096];
        this.mHybridData = initHybrid(4096);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        if (read(bArr) != 1) {
            return -1;
        }
        return bArr[0];
    }
}
