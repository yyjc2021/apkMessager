package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import com.facebook.orca.R;
import p000X.AbstractC36435HSq;
import p000X.C5Z3;
import p000X.HZO;

/* loaded from: classes8.dex */
public final class MaterialTextView extends HZO {
    public static int A00(Context context, TypedArray typedArray, int... iArr) {
        int dimensionPixelSize;
        int i = 0;
        do {
            int i2 = iArr[i];
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            if (typedArray.getValue(i2, typedValueA0g) && typedValueA0g.type == 2) {
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValueA0g.data});
                dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                typedArrayObtainStyledAttributes.recycle();
            } else {
                dimensionPixelSize = typedArray.getDimensionPixelSize(i2, -1);
            }
            i++;
            if (i >= 2) {
                break;
            }
        } while (dimensionPixelSize < 0);
        return dimensionPixelSize;
    }

    @Override // p000X.HZO, android.widget.TextView
    public void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        if (context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040d35, typedValueA0g, true) && typedValueA0g.type == 18 && typedValueA0g.data == 0) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, C5Z3.A0G);
        int iA00 = A00(getContext(), typedArrayObtainStyledAttributes, 1, 2);
        typedArrayObtainStyledAttributes.recycle();
        if (iA00 >= 0) {
            setLineHeight(iA00);
        }
    }
}
