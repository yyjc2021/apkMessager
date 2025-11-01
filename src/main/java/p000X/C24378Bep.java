package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bep, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24378Bep extends C1H4 {
    public FbUserSession A00;
    public CallerContext A01;
    public ReshareHubPreviewModel A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        long jA0G = AbstractC165627oS.A0G();
        long jA06 = AbstractC165617oR.A06();
        long jA062 = AbstractC22356AkH.A06();
        Integer num2 = C0RG.A1G;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, zA1b ? 1 : 0, jA06);
        Integer num3 = C0RG.A1O;
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA0G), zA1b ? 1 : 0, jA062);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        long jA0A = AbstractC22357AkI.A0A();
        C29X c29xA003 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA0A);
        Integer num4 = C0RG.A0C;
        C29X c29xA004 = C61682qx.A00(c29xA003, num4, zA1b ? 1 : 0, jA0A);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V3);
        c53eA0L.A2T(this.A01);
        ReshareHubPreviewModel reshareHubPreviewModel = this.A02;
        String str = reshareHubPreviewModel.A08;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA0L.A2P(uriA04);
        AbstractC22358AkJ.A19(c53eA0L, AbstractC165607oQ.A0E(), C53V.A05);
        AbstractC165627oS.A1I(AbstractC22352AkD.A0F(c53eA0L), c41681s62, c2h4A0V3, c2h4A0V2, c29xA004);
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), num4, zA1b ? 1 : 0, jA0A), num2, zA1b ? 1 : 0, jA0G);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        String str2 = reshareHubPreviewModel.A07;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0G;
        MigColorScheme migColorScheme = this.A03;
        long jA08 = AbstractC22358AkJ.A08();
        C29X c29xA006 = C61682qx.A00(null, num4, zA1b ? 1 : 0, jA08);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA006, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29X c29xA0N = AbstractC22362AkN.A0N(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num4, zA1b ? 1 : 0, jA08), num, 100.0f, zA1b ? 1 : 0), 2.0d, zA1b ? 1 : 0);
        C41681s6 c41681s63 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA007 = C61682qx.A00(C61682qx.A00(null, num4, zA1b ? 1 : 0, jA06), num, zA1b ? 1 : 0, jA06);
        C41681s6 c41681s64 = c2h4A0V5.A00;
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V6);
        AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A44, c45761zkA0O);
        c2ggA0K.A2P(-1);
        AbstractC165627oS.A1H(AbstractC22352AkD.A0E(c2ggA0K), c41681s64, c2h4A0V6, c2h4A0V5, c29xA007);
        C29X c29xA0O = AbstractC165637oT.A0O(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num4, zA1b ? 1 : 0, jA06), num, 100.0f, zA1b ? 1 : 0), num2, 4.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s64);
        CharSequence text = AbstractC480329m.A00(c2h4A0V7).getText(2132031716);
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num4, zA1b ? 1 : 0, jA06), null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, text, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s64, c2h4A0V7, c2h4A0V5, c29xA0O);
        AbstractC165627oS.A1I(C2H5.A0Y(c41681s63, c2h4A0V5, c29xA0N), c41681s62, c2h4A0V4, c2h4A0V2, c29xA005);
        AbstractC22353AkE.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA002);
        C29X c29xA0O2 = AbstractC165637oT.A0O(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), num3, 10.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s6);
        String str3 = this.A02.A05;
        C29T c29t2 = C29T.A02;
        MigColorScheme migColorScheme2 = this.A03;
        AbstractC165627oS.A1H(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t2, migColorScheme2, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V8, c2h4A0V, c29xA0O2);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0U);
    }
}
