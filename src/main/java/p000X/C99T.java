package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;

/* renamed from: X.99T, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C99T extends GradientDrawable {
    public C99T(Context context, float f, int i) {
        setStroke(1, 0);
        setColor(i);
        setShape(0);
        float fA00 = C0CS.A00(context, f);
        float[] fArr = {fA00, fA00, fA00, fA00, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC165637oT.A1U(fArr, fA00);
        setCornerRadii(fArr);
    }
}
