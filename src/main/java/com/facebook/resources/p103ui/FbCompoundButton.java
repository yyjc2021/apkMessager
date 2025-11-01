package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;

/* loaded from: classes8.dex */
public class FbCompoundButton extends CompoundButton {
    public FbCompoundButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0y);
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FbCompoundButton(Context context) {
        super(context);
    }

    public FbCompoundButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0y);
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FbCompoundButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0y);
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }
}
