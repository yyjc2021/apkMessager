package com.facebook.fresco.vito.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import p000X.AbstractC36438HSt;
import p000X.C24750yX;
import p000X.JC0;
import p000X.JPX;

/* loaded from: classes8.dex */
public final class ImageViewWithAspectRatio extends ImageView {
    public float A00;
    public final JPX A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewWithAspectRatio(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = 1.0f;
        this.A01 = new JPX();
    }

    public final void A00(float f) {
        if (this.A00 != f) {
            this.A00 = f;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        JPX jpx = this.A01;
        jpx.A01 = i;
        jpx.A00 = i2;
        JC0.A00(getLayoutParams(), jpx, this.A00, AbstractC36438HSt.A0D(this), AbstractC36438HSt.A0H(this));
        super.onMeasure(jpx.A01, jpx.A00);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewWithAspectRatio(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A00 = 1.0f;
        this.A01 = new JPX();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewWithAspectRatio(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A00 = 1.0f;
        this.A01 = new JPX();
    }
}
