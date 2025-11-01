package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgG */
/* loaded from: classes6.dex */
public final class C24467BgG extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public List A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2T(this.A02);
        c93934aXA0X.A2a(false);
        AbstractC22354AkF.A1W(c93934aXA0X, c2h4A0V, 2132021240);
        c93934aXA0X.A01.A09 = AbstractC480029j.A08(c2h4A0V, this.A00);
        c93934aXA0X.A2P();
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0X, this.A03);
        C29Y c29y = C29X.A02;
        C29X c29xA0F = AbstractC22362AkN.A0F(null);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA00 = c29xA0F.A00(C61692qy.A01(null, C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.AeB()), 2));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        List list = this.A04;
        C24750yX.A0G(list, 2);
        C24103BaO c24103BaO = new C24103BaO();
        c24103BaO.A00 = migColorScheme;
        c24103BaO.A01 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24103BaO, c41681s6, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
