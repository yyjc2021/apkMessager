package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class INM extends C1H4 {
    public C39411Iob A00;
    public JA9 A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = this.A05 ? 2132020936 : 2132024896;
        C29Y c29y = C29X.A02;
        C39411Iob c39411Iob = this.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(null, C0RG.A0A, 0, c39411Iob.A00), C0RG.A08, "single_profile_login_btn");
        C28u c28u = C28u.STRETCH;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        Integer num = c39411Iob.A05;
        Integer num2 = C0RG.A00;
        c2h4A0V.A00(new IQF(EnumC40080Izu.FILLED, null, JGJ.A00(c2h4A0V, this.A04 ? 1 : 0), strA08, num, num2, num2, HUP.A00(c2h4A0V, this, 35), this.A06));
        return C2H5.A0L(c41681s6, c2h4A0V, c29xA0T, c28u, enumC49622Gn);
    }
}
