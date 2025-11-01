package p000X;

/* loaded from: classes10.dex */
public final class RJ2 implements InterfaceC55947Rt1 {
    public long A00;
    public C6OJ A01;
    public String A02;
    public int A03;
    public int A04;
    public InterfaceC56102Rvs A05;
    public boolean A06;

    @Override // p000X.InterfaceC55947Rt1
    public void AHt(C6OJ c6oj) {
        AbstractC116205dI.A02(this.A05);
        if (this.A06) {
            int iA05 = c6oj.A05();
            int i = this.A03;
            if (i < 10) {
                int iMin = Math.min(iA05, 10 - i);
                byte[] bArr = c6oj.A02;
                int i2 = c6oj.A01;
                C6OJ c6oj2 = this.A01;
                System.arraycopy(bArr, i2, c6oj2.A02, i, iMin);
                if (this.A03 + iMin == 10) {
                    if (73 != AbstractC50865Og0.A09(c6oj2, 0) || 68 != c6oj2.A0B() || 51 != c6oj2.A0B()) {
                        AbstractC116545dq.A04("Id3Reader", "Discarding invalid ID3 tag");
                        this.A06 = false;
                        return;
                    } else {
                        c6oj2.A0Y(3);
                        this.A04 = c6oj2.A0A() + 10;
                    }
                }
            }
            int iA07 = AbstractC50863Ofy.A07(this.A04, this.A03, iA05);
            this.A05.CtJ(c6oj, iA07);
            this.A03 += iA07;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        c53979QkH.A03();
        C53979QkH.A02(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 5);
        this.A05 = interfaceC56102RvsDFQ;
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        C53979QkH.A02(c53979QkH);
        c133136NoA0M.A0W = c53979QkH.A01;
        c133136NoA0M.A01(this.A02);
        c133136NoA0M.A02("application/id3");
        InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
        int i;
        InterfaceC56102Rvs interfaceC56102Rvs = this.A05;
        AbstractC116205dI.A02(interfaceC56102Rvs);
        if (this.A06 && (i = this.A04) != 0 && this.A03 == i) {
            long j = this.A00;
            AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
            InterfaceC56102Rvs.A01(interfaceC56102Rvs, i, j);
            this.A06 = false;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        if ((i & 4) != 0) {
            this.A06 = true;
            this.A00 = j;
            this.A04 = 0;
            this.A03 = 0;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A06 = false;
        this.A00 = -9223372036854775807L;
    }
}
