package p000X;

import java.util.Arrays;

/* renamed from: X.Pta, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52800Pta {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public InterfaceC56102Rvs A0A;
    public C54680RIe A0B;
    public int[] A0C;
    public long[] A0D;

    public C53740Qa6 A00(long j) {
        int i;
        C53745QaB c53745QaB;
        if (this.A07 == 0) {
            c53745QaB = new C53745QaB(0L, this.A09);
        } else {
            int i2 = (int) (j / (this.A08 / this.A02));
            int[] iArr = this.A0C;
            int iBinarySearch = Arrays.binarySearch(iArr, i2);
            if (iBinarySearch < 0) {
                i = -(iBinarySearch + 2);
            } else {
                do {
                    iBinarySearch--;
                    if (iBinarySearch < 0) {
                        break;
                    }
                } while (iArr[iBinarySearch] == i2);
                i = iBinarySearch + 1;
            }
            int iMax = Math.max(0, i);
            int i3 = this.A0C[iMax];
            long j2 = this.A08 / this.A02;
            long j3 = i3 * j2;
            long[] jArr = this.A0D;
            long j4 = jArr[iMax];
            if (i3 == i2) {
                c53745QaB = new C53745QaB(j3, j4);
            } else {
                c53745QaB = new C53745QaB(j3, j4);
                int i4 = iMax + 1;
                if (i4 < jArr.length) {
                    return C53740Qa6.A00(c53745QaB, r8[i4] * j2, jArr[i4]);
                }
            }
        }
        return new C53740Qa6(c53745QaB, c53745QaB);
    }
}
