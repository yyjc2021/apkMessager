package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.857 */
/* loaded from: classes5.dex */
public final class AnonymousClass857 extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final C29W A05;
    public final InterfaceC22270Aiq A06;
    public final InterfaceC1519178w A07;
    public final InterfaceC22036AeY A08;
    public final InterfaceC875945w A09;
    public final EnumC130866Dq A0A;
    public final CharSequence A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public AnonymousClass857(C29W c29w, InterfaceC22270Aiq interfaceC22270Aiq, InterfaceC1519178w interfaceC1519178w, InterfaceC22036AeY interfaceC22036AeY, InterfaceC875945w interfaceC875945w, EnumC130866Dq enumC130866Dq, CharSequence charSequence, String str, String str2, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(enumC130866Dq, 2);
        C24750yX.A0G(interfaceC1519178w, 4);
        C24750yX.A0G(charSequence, 7);
        this.A0C = str;
        this.A0A = enumC130866Dq;
        this.A08 = interfaceC22036AeY;
        this.A07 = interfaceC1519178w;
        this.A06 = interfaceC22270Aiq;
        this.A02 = i;
        this.A0B = charSequence;
        this.A03 = i2;
        this.A00 = i3;
        this.A0D = str2;
        this.A04 = i4;
        this.A01 = i5;
        this.A0F = z;
        this.A0H = z2;
        this.A0G = z3;
        this.A05 = c29w;
        this.A0E = true;
        this.A09 = interfaceC875945w;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        long jA05;
        C29X c29x;
        C29X c29xA0L;
        C61692qy c61692qyA0t;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Object objA00 = C2J4.A00(c479229a, new C186738qX(16, fbUserSessionA06, this, c479229a), new Object[]{this.A07, this.A0B, this.A08, Integer.valueOf(this.A02)});
        EnumC130866Dq enumC130866Dq = this.A0A;
        InterfaceC22270Aiq interfaceC22270Aiq = this.A06;
        int i2 = this.A03;
        CharSequence charSequence = (CharSequence) C2J4.A00(c479229a, new C186768qa(4, objA00, this, c479229a, fbUserSessionA06), new Object[]{objA00, enumC130866Dq, interfaceC22270Aiq, Integer.valueOf(i2)});
        C29Y c29y = C29X.A02;
        if (this.A0G) {
            jA05 = AbstractC165617oR.A04();
        } else {
            if (this.A0H) {
                i = C01882._name_removed__res_0x7f19001b;
            } else {
                boolean z = this.A0F;
                i = C01882._name_removed__res_0x7f190039;
                if (z) {
                    i = 2132344837;
                }
            }
            jA05 = AbstractC480029j.A05(c479229a, i);
        }
        Integer num = C0RG.A06;
        C29X c29x2 = new C29X(null, new C61682qx(num, 0, jA05));
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C03R[] c03rArr = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
        C24750yX.A0G(fbUserSessionA06, 1);
        C24750yX.A0G(charSequence, 2);
        C29W c29w = this.A05;
        long jA052 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190030);
        if (this.A0F) {
            if (enumC130866Dq == EnumC130866Dq.A0G || enumC130866Dq == EnumC130866Dq.A0D) {
                C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A01, "android.widget.Button", 0), C0RG.A0u, 2, this.A0E);
                Integer num2 = C0RG.A00;
                c29xA0L = AbstractC165637oT.A0L(C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0P(c29xA0R, num2, 0), C0RG.A0G, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19001b)), C0RG.A0H, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19001b)), AbstractC165607oQ.A0s(num, 0, AbstractC480029j.A01(c479229a)), 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19001b));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
                gradientDrawable.setColor(this.A00);
                c61692qyA0t = AbstractC165607oQ.A0t(num2, gradientDrawable, 2);
            } else {
                c29xA0L = AbstractC165637oT.A0L(C61682qx.A00(AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A01, "android.widget.Button", 0), C0RG.A0u, 2, this.A0E), C0RG.A0H, 0, AbstractC480029j.A02(c479229a)), AbstractC165607oQ.A0s(num, 0, AbstractC480029j.A01(c479229a)), 0, AbstractC480029j.A03(c479229a));
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
                gradientDrawable2.setColor(this.A00);
                c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A00, gradientDrawable2, 2);
            }
            c29x = AbstractC165607oQ.A0d(c29xA0L, c61692qyA0t);
        } else {
            c29x = new C29X(new C29X(null, new C61692qy(C0RG.A0u, Boolean.valueOf(this.A0E), 2)), new C61682qx(C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19001f)));
        }
        C29X c29xA00 = c29x.A00(new C29X(new C29X(null, new C50192Ix(C0RG.A00, new C186558qE(this, 4))), new C50192Ix(C0RG.A0Y, new C186558qE(this, 5))));
        Typeface typeface = Typeface.DEFAULT;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(charSequence);
        c2imA05.A2z(null);
        c2imA05.A2o(i2);
        c2imA05.A2s(C2H6.A00(AbstractC480329m.A01(c479229a), jA052));
        c2imA05.A2u(0);
        c2imA05.A2v(typeface);
        c2imA05.A2n(-7829368);
        c2imA05.A2g(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
        c2imA05.A2c(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
        c2imA05.A2e(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
        c2imA05.A2b(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
        c2imA05.A30(c29w);
        c2imA05.A2k(0);
        c2imA05.A31(enumC49722Gy);
        c2imA05.A2h(1.0f);
        c2imA05.A37(false);
        c2imA05.A2m(0);
        c2imA05.A2l(Integer.MAX_VALUE);
        c2imA05.A33(null);
        c2imA05.A32(null);
        c2imA05.A2Y(C2H6.A00(AbstractC480329m.A01(c479229a), jDoubleToRawLongBits));
        c2imA05.A2Z(0.0f);
        c2imA05.A39(true);
        c2imA05.A35(true);
        c2imA05.A38(false);
        c2imA05.A36(true);
        c2imA05.A1m(null);
        c2imA05.A2y(null);
        AbstractC49322Fi.A00(c2imA05, c29xA00);
        c2h4.A00(new C2YA(c2imA05.A2N(), c03rArr, null));
        return C2H5.A0g(c41681s6, c2h4, c29x2, null, null, null, null, null, false);
    }
}
