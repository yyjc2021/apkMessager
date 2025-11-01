package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;

/* loaded from: classes8.dex */
public class FbToggleButton extends ToggleButton {
    public FbToggleButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1F);
        AbstractC36439HSu.A0v(context, typedArrayObtainStyledAttributes, this, 5);
        AbstractC36439HSu.A0y(context, typedArrayObtainStyledAttributes, this, 3);
        AbstractC36439HSu.A0x(context, typedArrayObtainStyledAttributes, this, 4);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId != 0) {
            setText(context.getText(resourceId));
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId2 != 0) {
            setTextOff(context.getText(resourceId2));
        }
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId3 != 0) {
            setTextOn(context.getText(resourceId3));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public FbToggleButton(Context context) {
        super(context);
    }

    public FbToggleButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        A00(context, attributeSet);
    }

    public FbToggleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
