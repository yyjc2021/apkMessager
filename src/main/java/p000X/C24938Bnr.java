package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bnr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24938Bnr extends C1H4 {
    public final MigColorScheme A00;
    public final InterfaceC36401HRb A01;
    public final FbUserSession A02;
    public final BSa A03;

    public C24938Bnr(FbUserSession fbUserSession, BSa bSa, MigColorScheme migColorScheme, InterfaceC36401HRb interfaceC36401HRb) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
        this.A03 = bSa;
        this.A01 = interfaceC36401HRb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A00;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22357AkI.A1L(migColorScheme, c93934aXA05, zA1b);
        c93934aXA05.A2b(zA1b);
        c93934aXA05.A2X("");
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, this.A01);
        C29X c29xA003 = C61672qw.A00(null, num2, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        BSa bSa = this.A03;
        C45441zC c45441zC = new C45441zC(C18O.A0Z());
        C24965BoI c24965BoI = new C24965BoI();
        c24965BoI.A02 = migColorScheme;
        c24965BoI.A01 = bSa;
        c24965BoI.A00 = c45441zC;
        c24965BoI.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24965BoI);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132031053);
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        C29X c29xA0J = AbstractC22362AkN.A0J(null, 48.0d, zA1b ? 1 : 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC22358AkJ.A1E(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0J, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031052);
        C29T c29t2 = C29T.A02;
        return AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, C0RG.A03, zA1b ? 1 : 0, AbstractC165627oS.A0G()), c29w, enumC49722Gy, C29V.A0B, null, c29t2, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA002);
    }
}
