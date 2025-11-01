package p000X;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.MEm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46540MEm extends FilterInputStream {
    public int A00;
    public boolean A01;
    public final int A02;
    public final byte[] A03;

    public C46540MEm(InputStream inputStream) {
        super(inputStream);
        this.A03 = new byte[16];
        this.A02 = 16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iMax;
        int i3;
        if (this.A01) {
            return -1;
        }
        int i4 = 0;
        if (i2 != 0) {
            do {
                int i5 = this.A00;
                int i6 = 0;
                if (i2 >= i5) {
                    int i7 = ((FilterInputStream) this).in.read(bArr, this.A00 + i, i2 - i5);
                    if (i7 == -1) {
                        this.A01 = true;
                        return -1;
                    }
                    int i8 = this.A00;
                    if (i8 > 0) {
                        System.arraycopy(this.A03, 0, bArr, i, i8);
                    }
                    int i9 = this.A00 + i7;
                    InputStream inputStream = ((FilterInputStream) this).in;
                    byte[] bArr2 = this.A03;
                    int i10 = this.A02;
                    int i11 = inputStream.read(bArr2, 0, i10);
                    if (i11 == -1) {
                        this.A01 = true;
                    } else {
                        i6 = i11;
                    }
                    int i12 = i10 - i6;
                    iMax = Math.max(0, i9 - i12) + i;
                    int iMin = Math.min(i12, i9);
                    if (iMin > 0) {
                        if (i6 > 0) {
                            System.arraycopy(bArr2, 0, bArr2, iMin, i6);
                        }
                        System.arraycopy(bArr, iMax, bArr2, 0, iMin);
                    }
                    i3 = iMin + i6;
                    this.A00 = i3;
                    i4 = iMax - i;
                } else {
                    int i13 = i5 - i2;
                    byte[] bArr3 = this.A03;
                    System.arraycopy(bArr3, 0, bArr, i, i2);
                    System.arraycopy(bArr3, i2, bArr3, 0, i13);
                    InputStream inputStream2 = ((FilterInputStream) this).in;
                    int i14 = this.A02;
                    int i15 = inputStream2.read(bArr3, i13, i14 - i13);
                    if (i15 == -1) {
                        System.arraycopy(bArr3, 0, bArr3, i2, i13);
                        System.arraycopy(bArr, i, bArr3, 0, i2);
                        this.A01 = true;
                        return -1;
                    }
                    int i16 = i15 + i13;
                    int i17 = i14 - i16;
                    iMax = Math.max(0, i2 - i17) + i;
                    int iMin2 = Math.min(i17, i2);
                    if (iMin2 > 0) {
                        if (i16 > 0) {
                            System.arraycopy(bArr3, 0, bArr3, iMin2, i16);
                        }
                        System.arraycopy(bArr, iMax, bArr3, 0, iMin2);
                    }
                    i3 = iMin2 + i16;
                    this.A00 = i3;
                    i4 = iMax - i;
                }
            } while (i4 == 0);
        }
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i;
        byte[] bArr = new byte[1];
        do {
            i = read(bArr, 0, 1);
        } while (i == 0);
        if (i == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
