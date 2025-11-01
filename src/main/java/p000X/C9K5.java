package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9K5 */
/* loaded from: classes5.dex */
public final class C9K5 extends C1H4 {
    public MigColorScheme A00;
    public CharSequence A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0J = AbstractC165637oT.A0J(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA06), 0, AbstractC165627oS.A0G()), 44.0d, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C195359Ji c195359JiA05 = C197009Pt.A05(c2h4A0V.A00);
        c195359JiA05.A2O(fbUserSessionA0G);
        c195359JiA05.A2S(this.A01);
        c195359JiA05.A2Q(C29T.A03);
        c195359JiA05.A2P(C29V.A09);
        c195359JiA05.A2R(this.A00);
        c195359JiA05.A01.A02 = Layout.Alignment.ALIGN_NORMAL;
        return AbstractC165607oQ.A0Y(C195359Ji.A06(c195359JiA05), c41681s6, c2h4A0V, c29xA0J);
    }
}
