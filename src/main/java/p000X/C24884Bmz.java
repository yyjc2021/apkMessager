package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bmz */
/* loaded from: classes6.dex */
public final class C24884Bmz extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    private final C26T A05(InterfaceC881248q interfaceC881248q, String str, String str2) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(AbstractC93754aD.A0S(num, 100.0f, 0), C0RG.A0H, 0, AbstractC165617oR.A05());
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA00, num, migColorScheme.BHB());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str, 0);
        c2heA0h.A2c();
        c2heA0h.A2U();
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s6, c2h4A0V, migColorScheme, c2heA0h, 0);
        AbstractC22358AkJ.A1P(c2heA0Y, str2);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0Y);
        return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0f);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC22361AkM.A0Q(C0RG.A08, zA1b ? 1 : 0, AbstractC165617oR.A05()), AbstractC22362AkN.A0m(this.A01));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(A05(c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018380), AbstractC480029j.A08(c2h4A0V, 2132018379)));
        c2h4A0V.A00(A05(c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018375), AbstractC480029j.A08(c2h4A0V, 2132018374)));
        c2h4A0V.A00(A05(c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018371), AbstractC480029j.A08(c2h4A0V, 2132018370)));
        return AbstractC165607oQ.A0Y(A05(c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018385), AbstractC480029j.A08(c2h4A0V, 2132018384)), c41681s6, c2h4A0V, c29xA0d);
    }
}
