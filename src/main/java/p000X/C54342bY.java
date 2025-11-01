package p000X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.2bY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54342bY extends InputStream {
    public int A00;
    public int A01;
    public final InterfaceC76753fy A02;

    public C54342bY(InterfaceC76753fy interfaceC76753fy) {
        C0CO.A01(Boolean.valueOf(!interfaceC76753fy.isClosed()));
        this.A02 = interfaceC76753fy;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.A02.size() - this.A01;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.A00 = this.A01;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public void reset() {
        this.A01 = this.A00;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        C0CO.A01(Boolean.valueOf(j >= 0));
        int iMin = Math.min((int) j, available());
        this.A01 += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i2);
            this.A02.read(this.A01, bArr, i, iMin);
            this.A01 += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0s("length=", "; regionStart=", "; regionLength=", bArr.length, i, i2));
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        InterfaceC76753fy interfaceC76753fy = this.A02;
        int i = this.A01;
        this.A01 = i + 1;
        return interfaceC76753fy.read(i) & 255;
    }
}
