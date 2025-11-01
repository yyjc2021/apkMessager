package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;

/* renamed from: X.JoL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41828JoL {
    public static final int[][] A00 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    public static ColorStateList A00(Context context, Integer num, Integer num2, Integer num3, Integer num4) {
        int iA0B = -7829368;
        int iIntValue = num != null ? num.intValue() : AbstractC36439HSu.A04(context.getTheme(), com.facebook.orca.R.attr._name_removed__res_0x7f04023d, -7829368);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{com.facebook.orca.R.attr._name_removed__res_0x7f040250});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        int iIntValue2 = num2 != null ? num2.intValue() : colorStateList == null ? -7829368 : colorStateList.getDefaultColor();
        int iIntValue3 = num3 != null ? num3.intValue() : colorStateList == null ? -7829368 : AbstractC36437HSs.A0B(colorStateList, new int[]{-16842910});
        if (num4 != null) {
            iA0B = num4.intValue();
        } else if (colorStateList != null) {
            iA0B = AbstractC36437HSs.A0B(colorStateList, new int[]{-16842910});
        }
        return new ColorStateList(A00, new int[]{iIntValue, iIntValue2, iIntValue3, iA0B});
    }

    public static ColorStateList A01(Context context, Integer num, Integer num2, Integer num3, Integer num4) {
        int iA06;
        int iA062;
        int iIntValue = num != null ? num.intValue() : AbstractC36439HSu.A04(context.getTheme(), R.attr.colorControlActivated, -7829368);
        int iIntValue2 = num2 != null ? num2.intValue() : AbstractC36439HSu.A04(context.getTheme(), R.attr.colorForeground, -7829368);
        if (num3 != null) {
            iA06 = num3.intValue();
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.colorControlActivated});
            iA06 = AbstractC43351vP.A06(typedArrayObtainStyledAttributes.getColor(0, -7829368), AbstractC36435HSq.A0A(Color.alpha(iIntValue), 0.25f));
            typedArrayObtainStyledAttributes.recycle();
        }
        if (num4 != null) {
            iA062 = num4.intValue();
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{R.attr.colorForeground});
            iA062 = AbstractC43351vP.A06(typedArrayObtainStyledAttributes2.getColor(0, -7829368), AbstractC36435HSq.A0A(Color.alpha(iIntValue2), 0.25f));
            typedArrayObtainStyledAttributes2.recycle();
        }
        return new ColorStateList(A00, new int[]{iIntValue, iIntValue2, iA06, iA062});
    }
}
