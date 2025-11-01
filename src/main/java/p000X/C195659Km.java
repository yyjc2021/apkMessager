package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Km */
/* loaded from: classes5.dex */
public final class C195659Km extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public Function0 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long jA05;
        long jA04;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A03;
        C28u c28u = z ? C28u.FLEX_END : C28u.FLEX_START;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        if (z) {
            jA05 = AbstractC165617oR.A04();
            jA04 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009);
        } else {
            jA05 = AbstractC480029j.A05(c479229a, 2132344848);
            jA04 = AbstractC165617oR.A04();
        }
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0M(c29xA0d, AbstractC165607oQ.A0s(C0RG.A09, 0, jA05), 0, jA04), num, new C29964E3f(this, 33));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A06, 0, C18O.A05(EnumC45451zD.A04)), C0RG.A0G, 0, Double.doubleToRawLongBits(-r9.A00()));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
        InterfaceC187048r6.A00(this.A01, c2heA0p);
        AbstractC165607oQ.A1S(c2heA0p, c2h4A0V2, 2132023814);
        c2heA0p.A2V();
        c2heA0p.A2W();
        AbstractC165617oR.A1C(c2heA0p, EnumC45451zD.A07);
        AbstractC165627oS.A1I(c2heA0p.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0I(c41681s6, c2h4A0V, c29xA0Y, c28u);
    }
}
