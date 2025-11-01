package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfe */
/* loaded from: classes6.dex */
public final class C24429Bfe extends C1H4 {
    public FbUserSession A00;
    public C27014CnQ A01;
    public C26197CYd A02;
    public MigColorScheme A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24141Bb0 c24141Bb0;
        C24750yX.A0G(c479229a, 0);
        C26197CYd c26197CYd = this.A02;
        List listA0f = AbstractC22364AkP.A0f(c26197CYd.A00, c479229a);
        EnumC25924CJw enumC25924CJw = (EnumC25924CJw) AbstractC41083Jbs.A00(c26197CYd.A01, c479229a);
        if (enumC25924CJw == null) {
            enumC25924CJw = EnumC25924CJw.A03;
        }
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29482DtL.A00);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2T(this.A03);
        c93934aXA0h.A2a(false);
        AbstractC22354AkF.A1W(c93934aXA0h, c2h4A0V, 2132034212);
        c93934aXA0h.A2P();
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0h, C28260DSg.A00(this, 49));
        int iOrdinal = enumC25924CJw.ordinal();
        if (iOrdinal == 0) {
            C24750yX.A0G(fbUserSession, 1);
            C24141Bb0 c24141Bb02 = new C24141Bb0();
            c24141Bb02.A00 = fbUserSession;
            c24141Bb02.A01 = migColorScheme;
            c24141Bb0 = c24141Bb02;
        } else if (iOrdinal != 1) {
            C58H c58hA05 = C58G.A05(c41681s6);
            C27789D4g c27789D4g = new C27789D4g();
            C27789D4g.A00(c27789D4g, c479229a, this.A02.A08.labelId);
            c27789D4g.A04 = AbstractC480029j.A08(c479229a, 2132034213);
            c27789D4g.A01 = new ViewOnClickListenerC27922DEv(11, fbUserSession, c2jgA0T, this, c479229a);
            c27789D4g.A07 = AbstractC165627oS.A1Y(c2jgA0T);
            c27789D4g.A03 = this.A03;
            c58hA05.A2P(c27789D4g.A01());
            c2h4A0V.A00(c58hA05.A2N());
            if (iOrdinal != 2) {
                C24750yX.A0G(fbUserSession, 1);
                C24287BdM c24287BdM = new C24287BdM();
                c24287BdM.A00 = fbUserSession;
                c24287BdM.A01 = migColorScheme;
                c24287BdM.A02 = listA0f;
                c24141Bb0 = c24287BdM;
            } else {
                C24750yX.A0G(fbUserSession, 1);
                C24139Bay c24139Bay = new C24139Bay();
                c24139Bay.A00 = fbUserSession;
                c24139Bay.A01 = migColorScheme;
                c24141Bb0 = c24139Bay;
            }
        } else {
            C24750yX.A0G(fbUserSession, 1);
            C24286BdL c24286BdL = new C24286BdL();
            c24286BdL.A00 = fbUserSession;
            c24286BdL.A02 = migColorScheme;
            c24286BdL.A01 = c26197CYd;
            c24141Bb0 = c24286BdL;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24141Bb0);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0V);
    }
}
