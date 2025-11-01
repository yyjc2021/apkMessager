package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Be9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24336Be9 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29264Dpp.A00);
        C29673DwS c29673DwSA00 = C29673DwS.A00(c2jgA00, 28);
        C29961E3c c29961E3cA00 = C29961E3c.A00(c2jgA00, 18);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        InterfaceC875145m interfaceC875145m = this.A01;
        C18O.A1N(fbUserSession, 3, interfaceC875145m);
        CUT cut = new CUT();
        cut.A03 = c29673DwSA00;
        cut.A04 = c29961E3cA00;
        cut.A01 = fbUserSession;
        cut.A00 = contextA00;
        cut.A02 = interfaceC875145m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A02);
        c93934aXA05.A2V(this.A03);
        c93934aXA05.A20(AnonymousClass277.TOP, 100);
        c93934aXA05.A2a(false);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        MigColorScheme migColorScheme2 = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019714);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f);
        Integer num2 = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA05);
        long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19001f);
        Integer num3 = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jA052);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A02);
        C53292Zf c53292Zf = AbstractC53282Ze.A0B;
        C24750yX.A0D(c53292Zf);
        C29X c29xA01 = C61692qy.A01(null, num, C28u.CENTER, 1);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        c2h4A0V.A00(new C64792wc(fbUserSession, c29xA01, c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme, userKeyA0a, null, 0));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132019709);
        C29X c29xA0N = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(null, c2h4A0V, num3, 2132344911, 0), c2h4A0V, num2, 2132344938, 0);
        long jA04 = AbstractC480029j.A04(c2h4A0V);
        Integer num4 = C0RG.A1G;
        C29X c29xA003 = C61682qx.A00(c29xA0N, num4, 0, jA04);
        long jA042 = AbstractC480029j.A04(c2h4A0V);
        Integer num5 = C0RG.A02;
        C29X c29xA004 = C61682qx.A00(c29xA003, num5, 0, jA042);
        long jA053 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f1900f8);
        Integer num6 = C0RG.A0C;
        C29X c29xA005 = C61682qx.A00(c29xA004, num6, 0, jA053);
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A04;
        CJ7 cj7 = CJ7.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        int iA00 = enumC45451zD.A00();
        C29T c29t2 = C29T.A09;
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(new C25140Br7(fbUserSession, null, null, c29xA005, c29t2, cj7, enumC25925CJx, null, migColorScheme, strA082, 30, 1, iA00, true), c41681s62, c2h4A0V);
        String strA083 = AbstractC480029j.A08(c2h4A0P, 2132019708);
        C29T c29t3 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        c2h4A0P.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, C61682qx.A00(AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(null, c2h4A0P, num2, C01882._name_removed__res_0x7f19001f, 0), c2h4A0P, num3, C01882._name_removed__res_0x7f190037, 0), num4, 0, AbstractC480029j.A04(c2h4A0P)), null, enumC49722Gy, c29v2, null, c29t3, migColorScheme, null, strA083, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        String strA084 = AbstractC480029j.A08(c2h4A0P, 2132019706);
        c2h4A0P.A00(new C25140Br7(fbUserSession, AbstractC165607oQ.A0b(C29961E3c.A00(cut, 14)), null, AbstractC22361AkM.A0N(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num3, 0, AbstractC480029j.A00(c2h4A0P)), num4, 0, AbstractC480029j.A04(c2h4A0P)), num5, 0, AbstractC480029j.A04(c2h4A0P)), c2h4A0P, num6, C01882._name_removed__res_0x7f19004e, 0), c29t2, cj7, enumC25925CJx, null, migColorScheme, strA084, 0, 2, enumC45451zD.A00(), false));
        String strA085 = AbstractC480029j.A08(c2h4A0P, 2132019713);
        c2h4A0P.A00(new C25140Br7(fbUserSession, AbstractC165607oQ.A0b(C29961E3c.A00(cut, 15)), null, AbstractC22361AkM.A0N(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num3, 0, AbstractC480029j.A00(c2h4A0P)), num4, 0, AbstractC480029j.A04(c2h4A0P)), num5, 0, AbstractC480029j.A04(c2h4A0P)), c2h4A0P, num6, C01882._name_removed__res_0x7f19004e, 0), c29t2, cj7, enumC25925CJx, null, migColorScheme, strA085, 0, 1, enumC45451zD.A00(), false));
        String strA086 = AbstractC480029j.A08(c2h4A0P, 2132019710);
        c2h4A0P.A00(new C25140Br7(fbUserSession, AbstractC165607oQ.A0b(C29961E3c.A00(cut, 16)), null, AbstractC22361AkM.A0N(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num3, 0, AbstractC480029j.A00(c2h4A0P)), num4, 0, AbstractC480029j.A04(c2h4A0P)), num5, 0, AbstractC480029j.A04(c2h4A0P)), c2h4A0P, num6, C01882._name_removed__res_0x7f19004e, 0), c29t2, cj7, enumC25925CJx, null, migColorScheme, strA086, 0, 1, enumC45451zD.A00(), false));
        String strA087 = AbstractC480029j.A08(c2h4A0P, 2132019712);
        AbstractC165627oS.A1G(new C25140Br7(fbUserSession, AbstractC165607oQ.A0b(C29961E3c.A00(cut, 17)), null, AbstractC22361AkM.A0N(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num3, 0, AbstractC480029j.A00(c2h4A0P)), num4, 0, AbstractC480029j.A04(c2h4A0P)), num5, 0, AbstractC480029j.A04(c2h4A0P)), c2h4A0P, num6, C01882._name_removed__res_0x7f19004e, 0), c29t2, cj7, enumC25925CJx, null, migColorScheme, strA087, 0, 1, enumC45451zD.A00(), false), c41681s62, c2h4A0P, c2h4A0V);
        Object objA00 = c2jgA00.A00();
        String strA088 = AbstractC480029j.A08(c2h4A0V, 2132019707);
        String strA089 = AbstractC480029j.A08(c2h4A0V, 2132019707);
        return AbstractC165607oQ.A0Y(new C25098BqR(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(num2, 0.0f, 1)), c29v2, new DS3(objA00, cut, 14), EnumC94054aj.A02, this.A02, strA088, strA089, null, null, true), c41681s6, c2h4A0V, c29xA0d);
    }
}
