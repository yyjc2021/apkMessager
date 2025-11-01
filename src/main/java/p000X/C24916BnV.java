package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BnV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24916BnV extends C1H4 {
    public final InterfaceC36401HRb A00;
    public final FbUserSession A01;
    public final Integer A02;

    public C24916BnV(FbUserSession fbUserSession, InterfaceC36401HRb interfaceC36401HRb, Integer num) {
        C24750yX.A0G(interfaceC36401HRb, 2);
        this.A01 = fbUserSession;
        this.A00 = interfaceC36401HRb;
        this.A02 = num;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        FbUserSession fbUserSession = this.A01;
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A2T(C28260DSg.A00(this, 53));
        c93994adA05.A2R(migColorSchemeA0d);
        c93994adA05.A2S(EnumC34121dP.A03);
        c93994adA05.A0T();
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0C = false;
        c93994adA05.A2W(false);
        c93974ab.A0F = true;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context contextA00 = C41681s6.A00(c41681s62);
        C24750yX.A0G(fbUserSession, 0);
        Drawable drawableA04 = c50202Iy.A04(contextA00, fbUserSession, C2J0.A0B);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        C29Y c29y = C29X.A02;
        C29X c29xA0O = AbstractC22362AkN.A0O(AbstractC22362AkN.A0e(C61682qx.A00(null, C0RG.A00, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014)), c2h4A0V, C01882._name_removed__res_0x7f190014, 0), AbstractC22353AkE.A00(), 0);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA04, c41681s62, 0);
        AbstractC22357AkI.A19(scaleType, c29xA0O, c49312FhA0g);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorSchemeA0d, 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V, 2132026777);
        c2heA0n.A2Y();
        c2heA0n.A2D(true);
        c2heA0n.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        c93994adA05.A2Q(C2H5.A0V(c41681s6, c2h4A0V));
        Integer num = this.A02;
        if (num != null) {
            c93994adA05.A15(num.intValue());
            c93974ab.A0C = true;
        }
        return c93994adA05.A2N();
    }
}
