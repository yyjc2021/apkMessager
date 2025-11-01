package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPD extends C1H4 {
    public final long A00;
    public final C29X A01;
    public final C37262Hm3 A02;
    public final Function0 A03;

    public IPD(C29X c29x, C37262Hm3 c37262Hm3, Function0 function0, long j) {
        C18O.A1M(c29x, 2, function0);
        this.A00 = j;
        this.A01 = c29x;
        this.A02 = c37262Hm3;
        this.A03 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A01;
        C37262Hm3 c37262Hm3A00 = this.A02;
        if (c37262Hm3A00 == null) {
            c37262Hm3A00 = C37262Hm3.A00(c479229a, this.A00);
        }
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A05, c37262Hm3A00, 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165607oQ.A0d(c29x, c61692qyA0t), C0RG.A0N, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165607oQ.A0Y((C1GB) this.A03.invoke(), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0R);
    }
}
