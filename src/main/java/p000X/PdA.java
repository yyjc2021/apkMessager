package p000X;

import java.io.InputStream;

/* loaded from: classes10.dex */
public final class PdA extends InputStream {
    public InterfaceC56105Rw5 A00;
    public C53717QYy A01;
    public boolean A02;
    public boolean A03;
    public byte[] A04;
    public long A05;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A02) {
            return;
        }
        this.A00.close();
        this.A02 = true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        AbstractC116205dI.A06(!this.A02);
        if (!this.A03) {
            this.A00.CfB(this.A01);
            this.A03 = true;
        }
        int i3 = this.A00.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.A05 += i3;
        return i3;
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.A04;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
