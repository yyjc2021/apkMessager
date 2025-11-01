package p000X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BnH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24902BnH extends C1H4 {
    public FbUserSession A00;
    public C174088Ay A01;
    public static final long A03 = AbstractC165627oS.A0E();
    public static final long A02 = C18O.A05(EnumC45451zD.A07);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C174088Ay c174088Ay = this.A01;
        String str = c174088Ay.A0I;
        C24750yX.A0C(str);
        boolean zA1T = C18O.A1T(str.length());
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = AbstractC22352AkD.A05(zA1T ? 0 : enumC45451zD.A00());
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 0, jA05);
        Integer num = C0RG.A05;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA052);
        Drawable drawable = c174088Ay.A01;
        Integer num2 = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA002, num2, drawable);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C174088Ay c174088Ay2 = this.A01;
        EnumC34131dQ enumC34131dQ = c174088Ay2.A04;
        C49302Fg c49302FgA0e = null;
        if (enumC34131dQ != null) {
            c49302FgA0e = AbstractC22354AkF.A0e(C61682qx.A00(AbstractC165637oT.A0S(AbstractC165647oU.A0P(null, num2, 0, A03), num2, c28u), C0RG.A0B, 0, A02), AbstractC165637oT.A0X(AbstractC22355AkG.A0F().A0A(enumC34131dQ, c174088Ay2.A07.CsG(EnumC45781zm.A0H)), c2h4A0V.A00));
        }
        c2h4A0V.A00(c49302FgA0e);
        String str2 = c174088Ay.A0N;
        C29T c29t = c174088Ay.A06;
        C24750yX.A0C(c29t);
        C29V c29v = c174088Ay.A05;
        C24750yX.A0C(c29v);
        MigColorScheme migColorScheme = c174088Ay.A07;
        C24750yX.A0C(migColorScheme);
        C24472BgL c24472BgL = null;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61682qx.A00(null, C0RG.A07, 0, AbstractC22359AkK.A06()), num, 0, AbstractC22352AkD.A04(zA1T ? enumC45451zD.A00() : 0)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (zA1T) {
            View.OnClickListener onClickListener = c174088Ay.A02;
            if (onClickListener == null) {
                throw AnonymousClass001.A0O();
            }
            C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
            C24750yX.A0G(fbUserSession, 1);
            c24472BgL = new C24472BgL();
            c24472BgL.A01 = fbUserSession;
            c24472BgL.A04 = str;
            c24472BgL.A03 = migColorScheme;
            c24472BgL.A00 = onClickListener;
            c24472BgL.A02 = c29xA0P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return AbstractC22354AkF.A0b(c24472BgL, c41681s6, c2h4A0V, c29xA0T);
    }
}
