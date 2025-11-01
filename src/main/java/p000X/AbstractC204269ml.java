package p000X;

import android.graphics.RectF;
import android.view.View;

/* renamed from: X.9ml */
/* loaded from: classes5.dex */
public abstract class AbstractC204269ml {
    public static final RectF A00(View view) {
        RectF rectF = new RectF();
        int[] iArr = C8tL.A05;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        float f = i;
        rectF.set(f, i2, f + (view.getWidth() * view.getScaleX()), i2 + (view.getHeight() * view.getScaleY()));
        return rectF;
    }
}
