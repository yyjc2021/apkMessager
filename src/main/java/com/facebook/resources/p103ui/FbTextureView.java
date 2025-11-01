package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.TextureView;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;

/* loaded from: classes8.dex */
public class FbTextureView extends TextureView {
    public FbTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1E);
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FbTextureView(Context context) {
        super(context);
    }

    public FbTextureView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1E);
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public FbTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1E);
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
    }
}
