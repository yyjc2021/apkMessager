package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bdx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24324Bdx extends C1H4 {
    public FbUserSession A00;
    public BW5 A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A03, this.A01, null, this.A02, false));
        MigColorScheme migColorScheme = this.A02;
        new C64X(migColorScheme.BHB()).D3p(AbstractC165637oT.A05(c2h4A0V, 12.0d));
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.FLEX_END;
        Integer num = C0RG.A00;
        C29X c29xA0O = AbstractC22363AkO.A0O(C61692qy.A01(null, num, c28u, 1), num, 36.0d, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0L = AbstractC22361AkM.A0L(AbstractC165637oT.A0M(c29xA0O, AbstractC22353AkE.A0m(0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD)), 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c2h4A0V2.A00);
        c79063luA0f.A2S(EnumC34141dR.A16);
        c79063luA0f.A2Q();
        c79063luA0f.A2W(EnumC41021qm.A0D);
        c79063luA0f.A17(2132023722);
        c79063luA0f.A2Y(migColorScheme);
        AbstractC22356AkH.A1L(c79063luA0f, C29962E3d.A00(this, 48));
        AbstractC22358AkJ.A1D(c79063luA0f.A2O(), c41681s6, c2h4A0V2, c2h4A0V, c29xA0L);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
