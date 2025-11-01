package p000X;

import androidx.media3.common.util.Util;

/* renamed from: X.6Oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133336Oj {
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public C133336Oj(byte[] bArr) {
        int length = bArr.length;
        this.A03 = bArr;
        this.A01 = length;
    }

    public static void A00(C133336Oj c133336Oj) {
        int i = c133336Oj.A02;
        if (i >= 0) {
            int i2 = c133336Oj.A01;
            if (i < i2) {
                return;
            }
            if (i == i2 && c133336Oj.A00 == 0) {
                return;
            }
        }
        AbstractC116205dI.A06(false);
        throw C0RU.createAndThrow();
    }

    public int A01() {
        return ((this.A01 - this.A02) * 8) - this.A00;
    }

    public int A02() {
        AbstractC116205dI.A06(AnonymousClass001.A1O(this.A00));
        return this.A02;
    }

    public int A03(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = this.A00 + i;
        this.A00 = i2;
        int i3 = 0;
        while (i2 > 8) {
            i2 -= 8;
            this.A00 = i2;
            byte[] bArr = this.A03;
            int i4 = this.A02;
            this.A02 = i4 + 1;
            i3 |= (bArr[i4] & 255) << i2;
        }
        byte[] bArr2 = this.A03;
        int i5 = this.A02;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.A00 = 0;
            i5++;
            this.A02 = i5;
        }
        if (i5 < 0 || i5 >= this.A01) {
            A00(this);
        }
        return i6;
    }

    public void A04() {
        if (this.A00 != 0) {
            this.A00 = 0;
            this.A02++;
            A00(this);
        }
    }

    public void A05() {
        int i = this.A00 + 1;
        this.A00 = i;
        if (i == 8) {
            this.A00 = 0;
            this.A02++;
        }
        A00(this);
    }

    public void A06(int i) {
        int i2 = i / 8;
        this.A02 = i2;
        this.A00 = i - (i2 * 8);
        A00(this);
    }

    public void A07(int i) {
        int i2 = i / 8;
        int i3 = this.A02 + i2;
        this.A02 = i3;
        int i4 = this.A00 + (i - (i2 * 8));
        this.A00 = i4;
        if (i4 > 7) {
            this.A02 = i3 + 1;
            this.A00 = i4 - 8;
        }
        A00(this);
    }

    public void A08(int i) {
        AbstractC116205dI.A06(AnonymousClass001.A1O(this.A00));
        this.A02 += i;
        A00(this);
    }

    public void A09(C6OJ c6oj) {
        byte[] bArr = c6oj.A02;
        int i = c6oj.A00;
        this.A03 = bArr;
        this.A02 = 0;
        this.A00 = 0;
        this.A01 = i;
        A06(c6oj.A01 * 8);
    }

    public void A0A(byte[] bArr, int i) {
        int i2 = i >> 3;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.A03;
            int i4 = this.A02;
            int i5 = i4 + 1;
            this.A02 = i5;
            byte b = bArr2[i4];
            int i6 = this.A00;
            byte b2 = (byte) (b << i6);
            bArr[i3] = b2;
            bArr[i3] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
        }
        int i7 = i & 7;
        if (i7 != 0) {
            byte b3 = (byte) (bArr[i2] & (255 >> i7));
            bArr[i2] = b3;
            int i8 = this.A00;
            if (i8 + i7 > 8) {
                byte[] bArr3 = this.A03;
                int i9 = this.A02;
                this.A02 = i9 + 1;
                b3 = (byte) (b3 | ((bArr3[i9] & 255) << i8));
                bArr[i2] = b3;
                i8 -= 8;
                this.A00 = i8;
            }
            int i10 = i8 + i7;
            this.A00 = i10;
            byte[] bArr4 = this.A03;
            int i11 = this.A02;
            bArr[i2] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | b3);
            if (i10 == 8) {
                this.A00 = 0;
                this.A02 = i11 + 1;
            }
            A00(this);
        }
    }

    public void A0B(byte[] bArr, int i) {
        AbstractC116205dI.A06(AnonymousClass001.A1O(this.A00));
        System.arraycopy(this.A03, this.A02, bArr, 0, i);
        this.A02 += i;
        A00(this);
    }

    public boolean A0C() {
        boolean zA1N = AnonymousClass001.A1N(this.A03[this.A02] & (128 >> this.A00));
        A05();
        return zA1N;
    }

    public C133336Oj() {
        this.A03 = Util.A07;
    }
}
