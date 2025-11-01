package com.facebook.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import p000X.AbstractC43441vY;

/* loaded from: classes2.dex */
public class SquareFrameLayout extends CustomFrameLayout {
    public final int A00;

    public SquareFrameLayout(Context context) {
        super(context);
        this.A00 = 1;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            int i3 = this.A00;
            if (mode != 1073741824) {
                if (i3 == 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(size, mode);
                } else {
                    i = View.MeasureSpec.makeMeasureSpec(size2, mode2);
                }
            } else if (i3 == 0) {
                i2 = i;
            } else {
                i = i2;
            }
        } else {
            int i4 = this.A00;
            int iMin = Math.min(size, size2);
            if (i4 == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
            } else {
                i = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
    }

    public SquareFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2E);
        this.A00 = typedArrayObtainStyledAttributes.getInteger(0, 1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public SquareFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2E, i, 0);
        this.A00 = typedArrayObtainStyledAttributes.getInteger(0, 1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
