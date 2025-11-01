package p000X;

/* loaded from: classes10.dex */
public final class RJE implements InterfaceC55844Rqr {
    public C132756Mc A00;
    public QS1 A01;
    public InterfaceC56102Rvs A02;

    @Override // p000X.InterfaceC55844Rqr
    public void AHt(C6OJ c6oj) {
        long jA00;
        QS1 qs1 = this.A01;
        AbstractC116205dI.A02(qs1);
        synchronized (qs1) {
            long j = qs1.A00;
            jA00 = j != -9223372036854775807L ? j + qs1.A01 : qs1.A00();
        }
        long jA01 = this.A01.A01();
        if (jA00 == -9223372036854775807L || jA01 == -9223372036854775807L) {
            return;
        }
        C132756Mc c132756Mc = this.A00;
        if (jA01 != c132756Mc.A0R) {
            C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
            c133136NoA0N.A0P = jA01;
            C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
            this.A00 = c132756McA0O;
            this.A02.AVT(c132756McA0O);
        }
        int iA05 = c6oj.A05();
        this.A02.CtJ(c6oj, iA05);
        InterfaceC56102Rvs.A01(this.A02, iA05, jA00);
    }

    @Override // p000X.InterfaceC55844Rqr
    public void BTE(QS1 qs1, InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A01 = qs1;
        c53979QkH.A03();
        C53979QkH.A02(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 5);
        this.A02 = interfaceC56102RvsDFQ;
        interfaceC56102RvsDFQ.AVT(this.A00);
    }
}
