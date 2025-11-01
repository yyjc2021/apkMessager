package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.9OE */
/* loaded from: classes5.dex */
public final class C9OE extends C1H4 {
    public static final CallerContext A06 = CallerContext.A0B("MigXmaThreeColumnListItemLayoutSpec");
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    private final C197009Pt A05(Layout.Alignment alignment, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, CharSequence charSequence, boolean z, boolean z2) {
        if (charSequence == null) {
            return null;
        }
        C195359Ji c195359JiA05 = C197009Pt.A05(interfaceC881248q.AgU());
        c195359JiA05.A2O(fbUserSession);
        c195359JiA05.A2S(charSequence);
        c195359JiA05.A01.A01 = 1;
        c195359JiA05.A0G();
        c195359JiA05.A01.A02 = alignment;
        c195359JiA05.A2Q(z ? C29T.A0E : C29T.A02);
        c195359JiA05.A2P(z ? C29V.A09 : C29V.A0B);
        c195359JiA05.A2R(migColorScheme);
        c195359JiA05.A0q(z2 ? 40.0f : 25.0f);
        c195359JiA05.A0M();
        return C195359Ji.A06(c195359JiA05);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(C61682qx.A00(null, C0RG.A0H, 0, AbstractC165617oR.A03()), C0RG.A00, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A04(C01872._name_removed__res_0x7f18004f);
        ((HTF) c53gA0Q).A05 = C53V.A05;
        AbstractC165617oR.A18(c53eA06, c53gA0Q);
        c53eA06.A2S(C5LL.A02(str, null));
        c53eA06.A2T(A06);
        c53eA06.A0p(28.0f);
        c53eA06.A0a(28.0f);
        c53eA06.A0u(12.0f);
        c53eA06.A0G();
        c53eA06.A0D();
        c2h4A0V.A00(c53eA06.A00);
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A0B, 0, AbstractC165617oR.A06()), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        CharSequence charSequence = this.A01;
        MigColorScheme migColorScheme = this.A00;
        boolean z = this.A05;
        c2h4A0V2.A00(A05(Layout.Alignment.ALIGN_NORMAL, fbUserSessionA0G, c2h4A0V2, migColorScheme, charSequence, z, true));
        c2h4A0V2.A00(A05(Layout.Alignment.ALIGN_CENTER, fbUserSessionA0G, c2h4A0V2, migColorScheme, this.A03, z, false));
        c2h4A0V2.A00(A05(Layout.Alignment.ALIGN_OPPOSITE, fbUserSessionA0G, c2h4A0V2, migColorScheme, this.A04, z, false));
        return AbstractC165617oR.A0J(C2H5.A0b(c41681s62, c2h4A0V2, c29xA00), c41681s6, c2h4A0V, c29xA0P);
    }
}
