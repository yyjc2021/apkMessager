package p000X;

import java.util.List;

/* renamed from: X.ILh */
/* loaded from: classes8.dex */
public final class C38436ILh extends C1H4 {
    public AnonymousClass473 A00;
    public IOZ A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A02;
        if (list == null || list.isEmpty()) {
            return null;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 24.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A01);
        long jA04 = AbstractC165617oR.A04();
        C40977Ja7 c40977Ja7 = (C40977Ja7) AbstractC12100Xa.A0U(this.A02);
        AnonymousClass473 anonymousClass473 = this.A00;
        C24750yX.A0G(anonymousClass473, 0);
        return AbstractC165607oQ.A0Y(new C22828AsM(new C38580IQw(anonymousClass473, null, null, null, C41691Jls.A06.A00(anonymousClass473), c40977Ja7), null, null, null, null, null, jA04, jA04, false, false, false, false, true, true), c41681s6, c2h4A0V, c29xA0P);
    }
}
