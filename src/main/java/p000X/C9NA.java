package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9NA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NA extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("ContactShareXMAPreviewComponentSpec");
    public FbUserSession A00;
    public C21236ADr A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H1 c2h1;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(1.0d);
        C53C c53cA0E = null;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)), C0RG.A0C, 1.0f, 1);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 1, jDoubleToRawLongBits);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA003 = C61682qx.A00(c29xA002, C0RG.A0G, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA01 = C61692qy.A01(c29xA003, num, AbstractC203189kL.A00(contextA00, migColorScheme), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A03) {
            C21236ADr c21236ADr = this.A01;
            C53E c53eA06 = C53C.A06(c2h4A0V.A00);
            c53eA06.A0p(80.0f);
            c53eA06.A2P(c21236ADr.A00);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            ((HTF) c53gA0E).A0A = new BPD(27, 2.0f, 1717986877);
            ((HTF) c53gA0E).A05 = C53U.A01(45.0f, 0.0f, 0.0f, 45.0f);
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2T(A04);
            c53eA06.A0R();
            c53cA0E = AbstractC165617oR.A0E(c53eA06);
        }
        c2h4A0V.A00(c53cA0E);
        C21236ADr c21236ADr2 = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Uri uri = c21236ADr2.A00;
        int iA00 = C0CS.A00(AbstractC480329m.A00(c2h4A0V2), 80.0f);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(80.0d);
        C53462Zw c53462ZwA2N = null;
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, C0RG.A0Y, zA1b ? 1 : 0, jDoubleToRawLongBits2), C0RG.A0u, zA1b ? 1 : 0, jDoubleToRawLongBits2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        if (uri != null) {
            C53482Zy c53482ZyA05 = C53462Zw.A05(c2h4A0V3.A00, zA1b ? 1 : 0);
            c53482ZyA05.A2P(C53512a1.A00(uri));
            c53482ZyA05.A1J(iA00);
            c53482ZyA05.A19(iA00);
            C53462Zw c53462Zw = c53482ZyA05.A01;
            c53462Zw.A05 = iA00;
            c53462Zw.A0F = true;
            c53482ZyA05.A0z(22.0f);
            c53462ZwA2N = c53482ZyA05.A2N();
        }
        AbstractC165627oS.A1H(c53462ZwA2N, c41681s63, c2h4A0V3, c2h4A0V2, c29xA004);
        C2H1 c2h12 = null;
        C29X c29xA005 = C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String str = c21236ADr2.A02;
        if (str == null) {
            c2h1 = null;
        } else {
            C29T c29t = C29T.A0C;
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A09, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 2, true, zA1b, true, zA1b, zA1b, zA1b, zA1b);
        }
        c2h4A0V4.A00(c2h1);
        String str2 = c21236ADr2.A01;
        if (str2 != null) {
            C29T c29t2 = C29T.A04;
            c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, c29t2, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b);
        }
        c2h4A0V4.A00(c2h12);
        c2h4A0V2.A00(C2H5.A0C(c41681s63, c2h4A0V4, c29xA005));
        return AbstractC165617oR.A0J(C2H5.A0T(c41681s62, c2h4A0V2), c41681s6, c2h4A0V, c29xA01);
    }
}
