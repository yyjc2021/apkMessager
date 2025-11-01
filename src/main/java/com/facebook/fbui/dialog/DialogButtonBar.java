package com.facebook.fbui.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.C5EU;

/* loaded from: classes8.dex */
public class DialogButtonBar extends LinearLayout {
    public static final int[] A03 = {R.attr._name_removed__res_0x7f040053};
    public boolean A00;
    public C5EU A01;
    public Boolean A02;

    public DialogButtonBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = false;
        this.A02 = null;
        this.A01 = (C5EU) AbstractC272018e.A05(67704);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A03);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.A02 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view instanceof TextView) {
            ((TextView) view).setTransformationMethod(this.A01);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        setOrientation(0);
        super.onMeasure(i, i2);
        Boolean bool = this.A02;
        if (!(bool != null ? bool.booleanValue() : this.A00)) {
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                if (AbstractC36437HSs.A0I(this, i4) != 8) {
                    i3++;
                }
            }
            float measuredWidth2 = getMeasuredWidth() / i3;
            for (int i5 = 0; i5 < childCount; i5++) {
                if (getChildAt(i5).getMeasuredWidth() <= measuredWidth2) {
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        float measuredWidth3 = getMeasuredWidth();
        int iA0D = AbstractC36438HSt.A0D(this);
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    int lineCount = textView.getLayout().getLineCount();
                    int lineWidth = 0;
                    for (int i7 = 0; i7 < lineCount; i7++) {
                        lineWidth = (int) (lineWidth + textView.getLayout().getLineWidth(i7));
                    }
                    measuredWidth = lineWidth + (textView.getCompoundPaddingLeft() * lineCount) + (textView.getCompoundPaddingRight() * lineCount);
                } else {
                    measuredWidth = childAt.getMeasuredWidth();
                }
                iA0D += measuredWidth;
                if (iA0D > measuredWidth3) {
                }
            }
        }
        return;
        setOrientation(1);
        super.onMeasure(i, i2);
    }

    public DialogButtonBar(Context context) {
        super(context);
        this.A00 = false;
        this.A02 = null;
        this.A01 = (C5EU) AbstractC272018e.A05(67704);
    }
}
