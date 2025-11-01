package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bcw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24261Bcw extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        String strA0P = c41681s62.A0P(2132031206);
        CAZ cazA00 = CAZ.A00(COA.A0Y, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4M;
        String strA0P2 = c41681s62.A0P(2132031205);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s62);
        MigColorScheme migColorScheme = this.A02;
        C0DK c0dk = new C0DK(resourcesA0E);
        c0dk.A03(resourcesA0E.getString(2132031204));
        String string = resourcesA0E.getString(2132031203);
        C99o c99o = new C99o("https://www.facebook.com/communitystandards");
        c99o.A02 = zA1b;
        c99o.A03 = zA1b;
        SpannableString spannableStringA08 = AbstractC22364AkP.A08(c0dk, migColorScheme, c99o, string);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, BW5.A00(new BT7(DFH.A01(this, 89), null, c41681s62.A0P(2132031207), null), cazA00, strA0P, AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA0P2, spannableStringA08, null), new BSR(EnumC34131dQ.A47, c29v, c29t, c41681s62.A0P(2132031209), c41681s62.A0P(2132031208), null), new BSR(EnumC34131dQ.A6q, c29v, c29t, c41681s62.A0P(2132031211), c41681s62.A0P(2132031210), null))), null, migColorScheme, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
