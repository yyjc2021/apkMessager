package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BiU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24605BiU extends C1H4 {
    public FbUserSession A00;
    public C23961BSy A01;
    public BTC A02;
    public C26881Cl5 A03;
    public C26882Cl6 A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0U;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2S(2132022149);
        MigColorScheme migColorScheme2 = this.A05;
        c93934aXA05.A2T(migColorScheme2);
        c93934aXA05.A2a(zA1b);
        C28261DSh.A02(migColorScheme2, c93934aXA05, this, 142);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        if (this.A01.A00) {
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
            c22876At8A05.A2P(25.0f);
            c22876At8A05.A2Q(this.A05);
            C22876At8.A06(c2h4A0V2, c22876At8A05);
            c1gbA0U = C2H5.A0U(c41681s62, c2h4A0V2);
        } else {
            BTC btc = this.A02;
            C26881Cl5 c26881Cl5 = this.A03;
            AbstractC22360AkL.A0x(1, 2, fbUserSession, c26881Cl5, btc);
            C24367Bee c24367Bee = new C24367Bee();
            c24367Bee.A00 = fbUserSession;
            c24367Bee.A02 = c26881Cl5;
            c24367Bee.A01 = btc;
            c24367Bee.A03 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0U = c24367Bee;
        }
        return AbstractC165607oQ.A0Y(c1gbA0U, c41681s6, c2h4A0V, c29xA0V);
    }
}
