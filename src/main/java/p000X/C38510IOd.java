package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.fds.text.FDSText;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.IOd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38510IOd extends C1H4 {
    public static final Handler A02 = AnonymousClass001.A09();
    public C09Z A00;
    public InterfaceC44638Kzx A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i = 0;
        byte b = 0;
        byte b2 = 0;
        C24750yX.A0G(c479229a, 0);
        InterfaceC44638Kzx interfaceC44638Kzx = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        Drawable drawableB3t = interfaceC44638Kzx.B3t(contextA00);
        C45811zp c45811zp = C45801zo.A03;
        drawableB3t.setColorFilter(C45811zp.A00(AbstractC22353AkE.A03(contextA00, EnumC41571rt.A1U)));
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        K6A k6a = null;
        byte b3 = 0;
        byte b4 = 0;
        byte b5 = 0;
        int i2 = 1;
        gradientDrawableA0c.setColor(AbstractC36438HSt.A0O(new int[][]{AbstractC36435HSq.A1a(R.attr.state_pressed), new int[0]}, new C41601rw(contextA00, null).A00(EnumC41571rt.A12), new C41601rw(contextA00, null).A00(EnumC41571rt.A0r)));
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(null, 56.0d, 0);
        Integer num = C0RG.A00;
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165637oT.A0P(c29xA0J, num, 0), 16.0d, 0);
        if (!AbstractC47077Mbv.A00(contextA00)) {
            gradientDrawableA0c = null;
        }
        C29X c29xA01 = C61692qy.A01(c29xA0I, num, gradientDrawableA0c, 2);
        C43769Kkr c43769Kkr = new C43769Kkr(this, 1);
        Integer num2 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(c29xA01, num2, c43769Kkr, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableB3t, c41681s62, 0);
        c49312FhA0g.A0p(40.0f);
        c49312FhA0g.A0a(40.0f);
        c49312FhA0g.A0z(10.0f);
        c49312FhA0g.A16(C01903.bondi_overflow_row_component_primary_icon_background);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        String strAkF = interfaceC44638Kzx.AkF(C41681s6.A00(c41681s62));
        return AbstractC165607oQ.A0c(new FDSText(EnumC41571rt.A1X, (HTO) ((I1I) HTO.A00.A0J(null, C61682qx.A00(null, num2, 0, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()).A00))).A0O(), EnumC39850Ivv.A0G, null, new IF1(TextUtils.TruncateAt.END, k6a, b5 == true ? 1 : 0, b4 == true ? 1 : 0, b3 == true ? 1 : 0, i, i2, 524215, b2 == true ? 1 : 0, b == true ? 1 : 0), strAkF), c41681s6, c2h4A0V, c29xA012);
    }
}
