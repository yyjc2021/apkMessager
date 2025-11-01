package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IQN extends C1H4 {
    public final EnumC40032Iyw A00;
    public final EnumC40032Iyw A01;
    public final Integer A02;
    public final int A03;
    public final int A04;
    public final C29X A05;
    public final Integer A06;
    public final String A07;
    public final Function0 A08;
    public final boolean A09;

    public IQN(C29X c29x, EnumC40032Iyw enumC40032Iyw, EnumC40032Iyw enumC40032Iyw2, Integer num, Integer num2, String str, Function0 function0, int i, boolean z) {
        C24750yX.A0H(enumC40032Iyw, 1, str);
        this.A00 = enumC40032Iyw;
        this.A07 = str;
        this.A06 = num;
        this.A02 = num2;
        this.A04 = i;
        this.A03 = 1;
        this.A09 = z;
        this.A08 = function0;
        this.A01 = enumC40032Iyw2;
        this.A05 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        GradientDrawable gradientDrawableA09;
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43763Kkl.A00(c479229a, this, 31), new Object[]{this.A00, this.A02, this.A01});
        Integer num = this.A06;
        if (num != null) {
            int iIntValue = num.intValue();
            int i = this.A04;
            int i2 = this.A03;
            gradientDrawableA09 = AbstractC22355AkG.A09(0);
            gradientDrawableA09.setColor(iIntValue);
            gradientDrawableA09.setStroke(AbstractC165637oT.A05(c479229a, i2), 0);
            gradientDrawableA09.setCornerRadius(AbstractC165637oT.A05(c479229a, i));
        } else {
            gradientDrawableA09 = null;
        }
        boolean z = this.A09;
        float f = z ? 1.0f : 0.3f;
        C29Y c29y = C29X.A02;
        long jA05 = AbstractC165617oR.A05();
        Integer num2 = C0RG.A1G;
        C29X c29xA00 = C80U.A00(null, num2, jA05);
        String str = this.A07;
        if (str != null) {
            c29xA00 = AbstractC165637oT.A0U(c29xA00, str, 0);
        }
        Integer num3 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num3, gradientDrawableA09, 2);
        Integer num4 = C0RG.A01;
        C29X c29xA002 = AbstractC120875mq.A00(C61692qy.A01(c29xA01, num4, "android.widget.Button", 0), f);
        Function0 function0 = this.A08;
        if (function0 == null || !z) {
            C29X c29xA003 = c29xA002.A00(this.A05).A00(C61692qy.A01(null, num2, C43959KoC.A00, 2));
            C41681s6 c41681s6AgU = c479229a.AgU();
            return AbstractC22354AkF.A0b(new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, null), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA003);
        }
        C41681s6 c41681s6AgU2 = c479229a.AgU();
        AnonymousClass271 anonymousClass271A0b = AbstractC22354AkF.A0b(new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, null), c41681s6AgU2, AbstractC165627oS.A0V(c41681s6AgU2), c29xA002);
        KKZ kkz = new KKZ(num3, C0RG.A0N, num4);
        C29X c29x = this.A05;
        if (c29x == null) {
            c29x = c29y;
        }
        return AbstractC36435HSq.A16(anonymousClass271A0b, c29x, kkz, function0, null);
    }
}
