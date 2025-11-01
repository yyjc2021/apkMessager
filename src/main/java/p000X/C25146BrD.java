package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

/* renamed from: X.BrD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25146BrD extends C1H4 {
    public static final int A05(float f, int i, int i2) {
        return Color.argb((int) (Color.alpha(i) + ((Color.alpha(i2) - r4) * f)), (int) (Color.red(i) + ((Color.red(i2) - r8) * f)), (int) (Color.green(i) + ((Color.green(i2) - r7) * f)), (int) (Color.blue(i) + ((Color.blue(i2) - r6) * f)));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29192Dod.A00);
        C2JI.A00(c479229a, C29684Dwd.A01(c2jgA00, 30), AbstractC22352AkD.A1a());
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{A05(AbstractC22358AkJ.A02(c2jgA00), -13421773, -16777216), A05(AbstractC22358AkJ.A02(c2jgA00), -16777216, -13421773)});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        return C2H5.A0q(c479229a.A06, AbstractC165637oT.A0N(AbstractC93754aD.A0S(num, 100.0f, 0), AbstractC165607oQ.A0q(C0RG.A01, 100.0f, 0), num, gradientDrawable, 2));
    }
}
