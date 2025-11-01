package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.google.common.base.Preconditions;
import p000X.AbstractC36435HSq;
import p000X.AbstractC43441vY;
import p000X.C0RU;
import p000X.C272118f;
import p000X.C80963pR;
import p000X.HTK;

/* loaded from: classes8.dex */
public class FbEditText extends HTK {
    public int A00;
    public int A01;
    public C80963pR A02;

    public FbEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        HTK.A05(context, attributeSet, this);
        this.A01 = 0;
        this.A00 = 0;
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        C80963pR c80963pR = (C80963pR) C272118f.A01(114688);
        this.A02 = c80963pR;
        if (c80963pR == null) {
            Preconditions.checkNotNull(c80963pR);
            throw C0RU.createAndThrow();
        }
        addTextChangedListener(c80963pR);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A10);
        this.A01 = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.A00 = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.A01 == 0 || this.A00 == 0) {
            return;
        }
        getPaint().setShader(new LinearGradient(0.0f, 0.0f, AbstractC36435HSq.A04(this), AbstractC36435HSq.A05(this), this.A01, this.A00, Shader.TileMode.CLAMP));
    }

    public FbEditText(Context context) {
        super(context);
        this.A01 = 0;
        this.A00 = 0;
    }

    public FbEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        HTK.A05(context, attributeSet, this);
        this.A01 = 0;
        this.A00 = 0;
        A00(context, attributeSet);
    }
}
