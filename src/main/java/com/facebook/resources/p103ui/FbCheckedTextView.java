package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;

/* loaded from: classes8.dex */
public class FbCheckedTextView extends CheckedTextView {
    public FbCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0x);
        AbstractC36439HSu.A0y(context, typedArrayObtainStyledAttributes, this, 1);
        AbstractC36439HSu.A0w(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FbCheckedTextView(Context context) {
        super(context);
    }

    public FbCheckedTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        A00(context, attributeSet);
    }

    public FbCheckedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
