package com.facebook.widget.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.C42688KHg;
import p000X.HVJ;

/* loaded from: classes8.dex */
public class SimpleVariableTextLayoutView extends HVJ {
    public final C42688KHg A00;

    public SimpleVariableTextLayoutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C42688KHg c42688KHg = new C42688KHg();
        this.A00 = c42688KHg;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2A);
        String strA01 = AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 1);
        A09(strA01 == null ? "" : strA01);
        c42688KHg.A00 = typedArrayObtainStyledAttributes.getBoolean(0, false) ? null : TextUtils.TruncateAt.END;
        typedArrayObtainStyledAttributes.recycle();
    }

    public SimpleVariableTextLayoutView(Context context) {
        this(context, null, 0);
    }

    public SimpleVariableTextLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
