package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

/* renamed from: X.JoF */
/* loaded from: classes8.dex */
public abstract class AbstractC41822JoF {
    public static ColorStateList A00(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListA02;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListA02 = AbstractC08530Ft.A02(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListA02;
    }

    public static Drawable A01(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableA0U;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableA0U = AbstractC36437HSs.A0U(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableA0U;
    }

    public static boolean A02(Context context) {
        return AbstractC165617oR.A0A(context).fontScale >= 1.3f;
    }
}
