package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* renamed from: X.523 */
/* loaded from: classes4.dex */
public abstract class AnonymousClass523 {
    public static final ThreadLocal A00 = new ThreadLocal();
    public static final int[] A02 = {-16842910};
    public static final int[] A04 = {R.attr.state_focused};
    public static final int[] A05 = {R.attr.state_pressed};
    public static final int[] A01 = {R.attr.state_checked};
    public static final int[] A03 = new int[0];
    public static final int[] A06 = new int[1];

    public static int A00(Context context, int i) {
        ColorStateList colorStateListA02 = A02(context, i);
        if (colorStateListA02 != null && colorStateListA02.isStateful()) {
            return colorStateListA02.getColorForState(A02, colorStateListA02.getDefaultColor());
        }
        ThreadLocal threadLocal = A00;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        return AbstractC43351vP.A06(A01(context, i), Math.round(Color.alpha(r1) * f));
    }

    public static int A01(Context context, int i) {
        int[] iArr = A06;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList A02(Context context, int i) {
        int[] iArr = A06;
        iArr[0] = i;
        C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes((AttributeSet) null, iArr));
        try {
            return c1072451y.A00(0);
        } finally {
            c1072451y.A02.recycle();
        }
    }

    public static void A03(Context context, View view) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC1072351x.A09);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AnonymousClass000.A00(56));
                sbA0k.append(view.getClass());
                Log.e("ThemeUtils", AnonymousClass001.A0e(" is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).", sbA0k));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
