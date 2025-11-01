package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaSourceAttributionData;

/* renamed from: X.Bgs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24505Bgs extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public MediaSourceAttributionData A03;
    public C0K4 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53462Zw c53462ZwA2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA06 = AbstractC22359AkK.A06();
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        C2H1 c2h1 = null;
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), zA1b ? 1 : 0, jA06), AbstractC22354AkF.A00(), zA1b ? 1 : 0);
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC22361AkM.A0P(C61672qw.A00(c29xA0G, num, 100.0f, zA1b ? 1 : 0), C22383Akj.A0B(c479229a, this, 40));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MediaSourceAttributionData mediaSourceAttributionData = this.A03;
        Uri uri = mediaSourceAttributionData.A00;
        if (uri != null) {
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s63, zA1b ? 1 : 0);
            c53482ZyA05.A2P(C53512a1.A00(uri));
            int iA00 = C0CS.A00(C41681s6.A00(c41681s63), 16.0f);
            C53462Zw c53462Zw = c53482ZyA05.A01;
            c53462Zw.A05 = iA00;
            c53462Zw.A0F = true;
            C18O.A13(c53482ZyA05, enumC45451zD, AnonymousClass277.END);
            c53462ZwA2N = c53482ZyA05.A2N();
        } else {
            c53462ZwA2N = null;
        }
        c2h4A0V2.A00(c53462ZwA2N);
        String str = mediaSourceAttributionData.A03;
        C29T c29t = C29T.A05;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        String str2 = mediaSourceAttributionData.A02;
        if (str2 != null) {
            c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61692qy.A01(null, num, c28u, 1), null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b);
        }
        c2h4A0V.A00(c2h1);
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0P, enumC49622Gn);
    }
}
