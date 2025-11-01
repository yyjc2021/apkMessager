package p000X;

import android.graphics.drawable.GradientDrawable;

/* loaded from: classes8.dex */
public abstract class JFH {
    public static final GradientDrawable A00(float f, float f2, float f3, float f4, int i) {
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(0);
        float[] fArr = new float[8];
        fArr[0] = f;
        AbstractC93764aE.A1D(fArr, f, f2, f3, f4);
        gradientDrawableA0c.setCornerRadii(fArr);
        gradientDrawableA0c.setColor(i);
        return gradientDrawableA0c;
    }
}
