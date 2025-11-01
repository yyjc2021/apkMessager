package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;

/* renamed from: X.Jai, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41011Jai {
    public static void A00(Context context, C50122Iq c50122Iq, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC40559JJa.A00);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(6, 0);
        if (i2 != 0) {
            c50122Iq.A05(typedArrayObtainStyledAttributes.getFloat(9, 0.0f), typedArrayObtainStyledAttributes.getFloat(7, 0.0f), typedArrayObtainStyledAttributes.getFloat(8, 0.0f), i2);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (colorStateList != null) {
            c50122Iq.A0C(colorStateList);
        }
        if (dimensionPixelSize != 0) {
            c50122Iq.A0A(dimensionPixelSize);
        }
        if (i3 != -1) {
            c50122Iq.A0D(Typeface.defaultFromStyle(i3));
        }
    }

    public static void A01(Context context, C50122Iq c50122Iq, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC40559JJa.A01, 0, i);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId > 0) {
            A00(context, c50122Iq, resourceId);
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 15);
        int i2 = typedArrayObtainStyledAttributes.getInt(7, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        float f3 = typedArrayObtainStyledAttributes.getFloat(10, 0.0f);
        int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
        int i4 = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(6, false);
        int i5 = typedArrayObtainStyledAttributes.getInt(5, Integer.MAX_VALUE);
        int i6 = typedArrayObtainStyledAttributes.getInt(11, -1);
        int i7 = typedArrayObtainStyledAttributes.getInt(12, -1);
        typedArrayObtainStyledAttributes.recycle();
        c50122Iq.A0C(colorStateList);
        c50122Iq.A0A(dimensionPixelSize);
        c50122Iq.A05(f3, f, f2, i2);
        TextUtils.TruncateAt truncateAt = null;
        if (i3 != -1) {
            c50122Iq.A0D(Typeface.defaultFromStyle(i3));
        } else {
            c50122Iq.A0D(null);
        }
        if (i4 > 0 && i4 < 4) {
            truncateAt = TextUtils.TruncateAt.values()[i4 - 1];
        }
        c50122Iq.A0F(truncateAt);
        c50122Iq.A0I(z);
        c50122Iq.A08(i5);
        if (i6 > -1) {
            c50122Iq.A06(i6);
        }
        if (i7 > -1) {
            C50132Ir c50132Ir = c50122Iq.A06;
            if (c50132Ir.A07 != i7) {
                c50132Ir.A07 = i7;
                c50122Iq.A04 = null;
            }
        }
    }
}
