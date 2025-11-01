package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;

/* renamed from: X.9l5 */
/* loaded from: classes5.dex */
public abstract class AbstractC203609l5 {
    public static final ShapeDrawable A00(float f, int i) {
        float[] fArr = new float[8];
        C18Q.A0b(fArr, f);
        ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
        shapeDrawableA0E.mutate();
        shapeDrawableA0E.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        return shapeDrawableA0E;
    }
}
