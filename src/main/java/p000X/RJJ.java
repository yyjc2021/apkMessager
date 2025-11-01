package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RJJ implements InterfaceC55895Rrw {
    public int A00;
    public long A01;
    public long A02;
    public final int A03;
    public final C132756Mc A04;
    public final InterfaceC56085Rva A05;
    public final InterfaceC56102Rvs A06;
    public final PrC A07;

    public RJJ(InterfaceC56085Rva interfaceC56085Rva, InterfaceC56102Rvs interfaceC56102Rvs, PrC prC, String str, int i) throws C152217Ae {
        this.A05 = interfaceC56085Rva;
        this.A06 = interfaceC56102Rvs;
        this.A07 = prC;
        int i2 = prC.A03;
        int i3 = (prC.A00 * i2) / 8;
        int i4 = prC.A01;
        if (i4 != i3) {
            throw C152217Ae.A00(AbstractC10760Rg.A0C(i3, i4, "Expected block size: ", "; got: "));
        }
        int i5 = prC.A02;
        int i6 = i5 * i3;
        int i7 = i6 * 8;
        int iMax = Math.max(i3, i6 / 10);
        this.A03 = iMax;
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        c133136NoA0M.A01("audio/wav");
        c133136NoA0M.A02(str);
        c133136NoA0M.A03 = i7;
        c133136NoA0M.A0G = i7;
        c133136NoA0M.A0C = iMax;
        c133136NoA0M.A04 = i2;
        c133136NoA0M.A0J = i5;
        c133136NoA0M.A0F = i;
        this.A04 = AbstractC50863Ofy.A0O(c133136NoA0M);
    }

    @Override // p000X.InterfaceC55895Rrw
    public void BTD(int i, long j) {
        this.A05.CuW(new RIQ(this.A07, 1, i, j));
        this.A06.AVT(this.A04);
    }

    @Override // p000X.InterfaceC55895Rrw
    public void Crp(long j) {
        this.A02 = j;
        this.A00 = 0;
        this.A01 = 0L;
    }

    @Override // p000X.InterfaceC55895Rrw
    public boolean CtN(InterfaceC56108Rw8 interfaceC56108Rw8, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.A00) < (i2 = this.A03)) {
            int iCtI = this.A06.CtI(interfaceC56108Rw8, AbstractC50863Ofy.A09(i2 - i, j2), true);
            if (iCtI == -1) {
                j2 = 0;
            } else {
                this.A00 += iCtI;
                j2 -= iCtI;
            }
        }
        int i3 = this.A07.A01;
        int i4 = this.A00 / i3;
        if (i4 > 0) {
            long jA0D = this.A02 + Util.A0D(this.A01, r4.A02);
            int i5 = i4 * i3;
            int i6 = this.A00 - i5;
            this.A06.CtU(null, 1, i5, i6, jA0D);
            this.A01 += i4;
            this.A00 = i6;
        }
        return j2 <= 0;
    }
}
