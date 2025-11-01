package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;

/* renamed from: X.JqJ */
/* loaded from: classes8.dex */
public abstract class AbstractC41838JqJ {
    public static final ThreadLocal A00 = new ThreadLocal();
    public static final int[] A02 = {-16842910};
    public static final int[] A01 = new int[1];

    public static int A00(Context context, int i) {
        int[] iArr = A01;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            ColorStateList colorStateListA00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 0);
            if (colorStateListA00 != null && colorStateListA00.isStateful()) {
                return AbstractC36437HSs.A0B(colorStateListA00, A02);
            }
            ThreadLocal threadLocal = A00;
            TypedValue typedValueA0g = (TypedValue) threadLocal.get();
            if (typedValueA0g == null) {
                typedValueA0g = AbstractC36435HSq.A0g();
                threadLocal.set(typedValueA0g);
            }
            context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueA0g, true);
            return AbstractC36441HSw.A00(context, typedValueA0g.getFloat(), i);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int A01(Context context, int i) {
        int[] iArr = A01;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
