package com.facebook.xapp.messaging.threadview.renderer.audio;

import android.content.Context;
import android.util.AttributeSet;
import p000X.C24750yX;
import p000X.HTS;

/* loaded from: classes5.dex */
public final class ClipProgressLayout extends HTS {
    public double A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClipProgressLayout(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    @Override // p000X.HTS, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(((int) ((getMeasuredWidth() - r4) * this.A00)) + getPaddingLeft() + getPaddingRight(), getMeasuredHeight());
    }

    public final void setProgress(double d) {
        this.A00 = d;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipProgressLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = 1.0d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClipProgressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
