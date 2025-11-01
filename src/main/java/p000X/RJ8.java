package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJ8 implements InterfaceC55947Rt1 {
    public long A00;
    public C6OJ A01;
    public InterfaceC56102Rvs A02;
    public C53601QQz A03;
    public C53601QQz A04;
    public C53601QQz A05;
    public C52775PtB A06;
    public String A07;
    public boolean A08;
    public boolean[] A09;
    public long A0A;
    public C52724PsH A0B;
    public String A0C;
    public boolean A0D;

    private void A00(long j, int i, int i2, long j2) {
        if (!this.A08) {
            C53601QQz c53601QQz = this.A05;
            c53601QQz.A02(i2);
            C53601QQz c53601QQz2 = this.A03;
            c53601QQz2.A02(i2);
            if (c53601QQz.A01 && c53601QQz2.A01) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(Arrays.copyOf(c53601QQz.A03, c53601QQz.A00));
                arrayListA0t.add(Arrays.copyOf(c53601QQz2.A03, c53601QQz2.A00));
                C52723PsG c52723PsGA06 = AbstractC54069Qnd.A06(c53601QQz.A03, 4, c53601QQz.A00);
                C53998QlG c53998QlG = new C53998QlG(c53601QQz2.A03, 4, c53601QQz2.A00);
                int iA00 = C53998QlG.A00(c53998QlG);
                C53998QlG.A00(c53998QlG);
                c53998QlG.A04();
                c53998QlG.A04();
                C52410Pmr c52410Pmr = new C52410Pmr();
                c52410Pmr.A00 = iA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(c52723PsGA06.A0A), Integer.valueOf(c52723PsGA06.A06), Integer.valueOf(c52723PsGA06.A08));
                InterfaceC56102Rvs interfaceC56102Rvs = this.A02;
                C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                c133136NoA0M.A0W = this.A0C;
                c133136NoA0M.A01(this.A07);
                c133136NoA0M.A02("video/avc");
                c133136NoA0M.A0U = str;
                c133136NoA0M.A0O = c52723PsGA06.A0C;
                c133136NoA0M.A0B = c52723PsGA06.A07;
                c133136NoA0M.A0Q = new C133286Oe(null, c52723PsGA06.A04, c52723PsGA06.A03, c52723PsGA06.A05, c52723PsGA06.A02 + 8, c52723PsGA06.A01 + 8);
                c133136NoA0M.A01 = c52723PsGA06.A00;
                c133136NoA0M.A0a = arrayListA0t;
                int i3 = c52723PsGA06.A09;
                c133136NoA0M.A0D = i3;
                InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102Rvs);
                this.A08 = true;
                this.A06.A00.A01(i3);
                C52724PsH c52724PsH = this.A0B;
                c52724PsH.A06.append(c52723PsGA06.A0B, c52723PsGA06);
                c52724PsH.A05.append(c52410Pmr.A00, c52410Pmr);
                c53601QQz.A02 = false;
                c53601QQz.A01 = false;
                c53601QQz2.A02 = false;
                c53601QQz2.A01 = false;
            }
        }
        C53601QQz c53601QQz3 = this.A04;
        if (c53601QQz3.A02(i2)) {
            int iA01 = AbstractC54069Qnd.A01(c53601QQz3.A03, c53601QQz3.A00);
            C6OJ c6oj = this.A01;
            c6oj.A0Z(c53601QQz3.A03, iA01);
            c6oj.A0X(4);
            this.A06.A00.A02(c6oj, j2);
        }
        C52724PsH c52724PsH2 = this.A0B;
        boolean z = this.A08;
        if (c52724PsH2.A00 == 9) {
            if (z && c52724PsH2.A0A) {
                long j3 = c52724PsH2.A01;
                int i4 = i + ((int) (j - j3));
                long j4 = c52724PsH2.A04;
                if (j4 != -9223372036854775807L) {
                    long j5 = c52724PsH2.A03;
                    if (j3 != j5) {
                        int i5 = (int) (j3 - j5);
                        c52724PsH2.A08.CtU(null, c52724PsH2.A0B ? 1 : 0, i5, i4, j4);
                    }
                }
            }
            c52724PsH2.A03 = c52724PsH2.A01;
            c52724PsH2.A04 = c52724PsH2.A02;
            c52724PsH2.A0B = false;
            c52724PsH2.A0A = true;
        }
        boolean z2 = c52724PsH2.A09;
        boolean z3 = c52724PsH2.A0B;
        int i6 = c52724PsH2.A00;
        boolean z4 = true;
        if (i6 != 5 && (!z2 || i6 != 1)) {
            z4 = false;
        }
        boolean z5 = z3 | z4;
        c52724PsH2.A0B = z5;
        c52724PsH2.A00 = 24;
        if (z5) {
            this.A0D = false;
        }
    }

    private void A01(long j, int i, long j2) {
        if (!this.A08) {
            this.A05.A00(i);
            this.A03.A00(i);
        }
        this.A04.A00(i);
        C52724PsH c52724PsH = this.A0B;
        boolean z = this.A0D;
        c52724PsH.A00 = i;
        c52724PsH.A02 = j2;
        c52724PsH.A01 = j;
        c52724PsH.A09 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x007a  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        int i;
        InterfaceC56102Rvs interfaceC56102Rvs = this.A02;
        AbstractC116205dI.A02(interfaceC56102Rvs);
        int i2 = c6oj.A01;
        int i3 = c6oj.A00;
        byte[] bArr = c6oj.A02;
        long j = this.A0A;
        int iA05 = c6oj.A05();
        this.A0A = j + iA05;
        interfaceC56102Rvs.CtJ(c6oj, iA05);
        while (true) {
            int iA02 = AbstractC54069Qnd.A02(bArr, this.A09, i2, i3);
            if (iA02 == i3) {
                break;
            }
            int i4 = bArr[iA02 + 3] & 31;
            if (iA02 > 0) {
                int i5 = iA02 - 1;
                if (bArr[i5] == 0) {
                    iA02 = i5;
                    i = 4;
                } else {
                    i = 3;
                }
            }
            int i6 = iA02 - i2;
            if (i6 > 0) {
                if (!this.A08) {
                    this.A05.A01(bArr, i2, iA02);
                    this.A03.A01(bArr, i2, iA02);
                }
                this.A04.A01(bArr, i2, iA02);
            }
            int i7 = i3 - iA02;
            long j2 = this.A0A - i7;
            int i8 = 0;
            if (i6 < 0) {
                i8 = -i6;
            }
            A00(j2, i7, i8, this.A00);
            A01(j2, i4, this.A00);
            i2 = iA02 + i;
        }
        if (!this.A08) {
            this.A05.A01(bArr, i2, i3);
            this.A03.A01(bArr, i2, i3);
        }
        this.A04.A01(bArr, i2, i3);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A0C = C53979QkH.A01(c53979QkH);
        C53979QkH.A02(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 2);
        this.A02 = interfaceC56102RvsDFQ;
        C52724PsH c52724PsH = new C52724PsH();
        c52724PsH.A08 = interfaceC56102RvsDFQ;
        c52724PsH.A06 = AbstractC36435HSq.A0f();
        c52724PsH.A05 = AbstractC36435HSq.A0f();
        byte[] bArr = new byte[128];
        c52724PsH.A0C = bArr;
        c52724PsH.A07 = new C53998QlG(bArr, 0, 0);
        c52724PsH.A0A = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c52724PsH;
        this.A06.A00(interfaceC56085Rva, c53979QkH);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
        AbstractC116205dI.A02(this.A02);
        if (z) {
            QZi.A00(this.A06.A00, 0);
            A00(this.A0A, 0, 0, this.A00);
            long j = this.A0A;
            long j2 = this.A00;
            A01(j, 9, j2);
            A00(j, 0, 0, j2);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A00 = j;
        this.A0D |= AnonymousClass001.A1N(i & 2);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A0A = 0L;
        this.A0D = false;
        this.A00 = -9223372036854775807L;
        boolean[] zArr = this.A09;
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        C53601QQz c53601QQz = this.A05;
        c53601QQz.A02 = false;
        c53601QQz.A01 = false;
        C53601QQz c53601QQz2 = this.A03;
        c53601QQz2.A02 = false;
        c53601QQz2.A01 = false;
        C53601QQz c53601QQz3 = this.A04;
        c53601QQz3.A02 = false;
        c53601QQz3.A01 = false;
        QZi.A00(this.A06.A00, 0);
        C52724PsH c52724PsH = this.A0B;
        if (c52724PsH != null) {
            c52724PsH.A0A = false;
        }
    }
}
