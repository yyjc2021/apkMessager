package com.facebook.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import p000X.AbstractC36435HSq;
import p000X.C0DX;

/* loaded from: classes8.dex */
public class PillFrameLayout extends CustomFrameLayout {
    public final Path A00;

    public PillFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = AbstractC36435HSq.A0W();
        setLayerType(1, null);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.A00);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(635743029);
        super.onSizeChanged(i, i2, i3, i4);
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth()) / 2;
        Path path = this.A00;
        path.reset();
        float f = iMin;
        path.addRoundRect(new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight()), f, f, Path.Direction.CW);
        C0DX.A0C(33199830, iA06);
    }

    public PillFrameLayout(Context context) {
        this(context, null);
    }

    public PillFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
