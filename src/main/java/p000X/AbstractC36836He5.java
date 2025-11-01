package p000X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;

/* renamed from: X.He5 */
/* loaded from: classes8.dex */
public abstract class AbstractC36836He5 {
    public static final float A00(Context context, float f) {
        C24750yX.A0G(context, 0);
        return TypedValue.applyDimension(1, f, C18O.A08(context));
    }

    public static float A01(Context context, TextView textView, C2I2 c2i2, S2E s2e, boolean z) {
        textView.setTextColor(HY6.A02(s2e, z));
        textView.setHeight((int) A00(context, HY6.A01(C0RG.A0C)));
        return HY6.A00(c2i2.A02);
    }

    public static LinearLayout A02(Context context, View view) {
        view.setAlpha(0.0f);
        C0VG c0vgA03 = C0AH.A03(view);
        c0vgA03.A06(3000L);
        c0vgA03.A03(1.0f);
        c0vgA03.A05(200L);
        c0vgA03.A07(new LinearInterpolator());
        c0vgA03.A02();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(80);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins((int) A00(context, 20.0f), 0, (int) A00(context, 20.0f), (int) A00(context, 20.0f));
        layoutParams.weight = 1.0f;
        linearLayout.addView(view, layoutParams);
        return linearLayout;
    }
}
