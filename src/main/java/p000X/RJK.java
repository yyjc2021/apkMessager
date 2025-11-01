package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RJK implements InterfaceC55895Rrw {
    public static final int[] A0C = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] A0D = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public int A00;
    public int A01;
    public C132756Mc A02;
    public C6OJ A03;
    public InterfaceC56085Rva A04;
    public InterfaceC56102Rvs A05;
    public PrC A06;
    public byte[] A07;
    public int A08;
    public int A09;
    public long A0A;
    public long A0B;

    private void A00(int i) {
        long jA0D = this.A0B + Util.A0D(this.A0A, this.A06.A02);
        int i2 = i * 2 * this.A06.A03;
        this.A05.CtU(null, 1, i2, this.A09 - i2, jA0D);
        this.A0A += i;
        this.A09 -= i2;
    }

    @Override // p000X.InterfaceC55895Rrw
    public void BTD(int i, long j) {
        this.A04.CuW(new RIQ(this.A06, this.A00, i, j));
        this.A05.AVT(this.A02);
    }

    @Override // p000X.InterfaceC55895Rrw
    public void Crp(long j) {
        this.A08 = 0;
        this.A0B = j;
        this.A09 = 0;
        this.A0A = 0L;
    }

    @Override // p000X.InterfaceC55895Rrw
    public boolean CtN(InterfaceC56108Rw8 interfaceC56108Rw8, long j) {
        int i;
        int i2;
        int i3 = this.A01;
        int i4 = this.A09;
        PrC prC = this.A06;
        int i5 = i3 - (i4 / (prC.A03 * 2));
        int i6 = this.A00;
        int i7 = prC.A01;
        int i8 = (((i5 + i6) - 1) / i6) * i7;
        boolean z = false;
        if (j == 0) {
            z = true;
        } else {
            while (true) {
                int i9 = this.A08;
                if (i9 >= i8) {
                    break;
                }
                int i10 = interfaceC56108Rw8.read(this.A07, i9, AbstractC50863Ofy.A09(i8 - i9, j));
                if (i10 == -1) {
                    break;
                }
                this.A08 += i10;
            }
            z = true;
        }
        int i11 = this.A08 / i7;
        if (i11 > 0) {
            byte[] bArr = this.A07;
            C6OJ c6oj = this.A03;
            int i12 = 0;
            do {
                int i13 = 0;
                while (true) {
                    PrC prC2 = this.A06;
                    i2 = prC2.A03;
                    if (i13 >= i2) {
                        break;
                    }
                    byte[] bArr2 = c6oj.A02;
                    int i14 = prC2.A01;
                    int i15 = (i12 * i14) + (i13 * 4);
                    int i16 = (i2 * 4) + i15;
                    int i17 = (i14 / i2) - 4;
                    int iA04 = (short) (((bArr[i15 + 1] & 255) << 8) | (bArr[i15] & 255));
                    int iMin = Math.min(bArr[i15 + 2] & 255, 88);
                    int[] iArr = A0D;
                    int i18 = iArr[iMin];
                    int i19 = ((this.A00 * i12 * i2) + i13) * 2;
                    AbstractC50863Ofy.A1C(iA04, bArr2, i19);
                    bArr2[i19 + 1] = (byte) (iA04 >> 8);
                    for (int i20 = 0; i20 < i17 * 2; i20++) {
                        int i21 = bArr[((i20 / 8) * i2 * 4) + i16 + ((i20 / 2) % 4)] & 255;
                        int i22 = i21 >> 4;
                        if (i20 % 2 == 0) {
                            i22 = i21 & 15;
                        }
                        int i23 = ((((i22 & 7) * 2) + 1) * i18) >> 3;
                        if ((i22 & 8) != 0) {
                            i23 = -i23;
                        }
                        iA04 = AbstractC50864Ofz.A04(iA04 + i23, 32767, -32768);
                        i19 += i2 * 2;
                        AbstractC50863Ofy.A1C(iA04, bArr2, i19);
                        bArr2[i19 + 1] = (byte) (iA04 >> 8);
                        iMin = AbstractC50864Ofz.A04(iMin + A0C[i22], 88, 0);
                        i18 = iArr[iMin];
                    }
                    i13++;
                }
                i12++;
            } while (i12 < i11);
            int i24 = this.A00 * i11 * 2 * i2;
            c6oj.A0X(0);
            c6oj.A0W(i24);
            this.A08 -= i11 * i7;
            int i25 = c6oj.A00;
            this.A05.CtJ(c6oj, i25);
            int i26 = this.A09 + i25;
            this.A09 = i26;
            if (i26 / (this.A06.A03 * 2) >= i3) {
                A00(i3);
            }
        }
        if (z && (i = this.A09 / (this.A06.A03 * 2)) > 0) {
            A00(i);
        }
        return z;
    }
}
