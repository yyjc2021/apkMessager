package com.google.android.material.snackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC37304Hmt;

/* loaded from: classes8.dex */
public final class Snackbar$SnackbarLayout extends AbstractC37304Hmt {
    public Snackbar$SnackbarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        int iA0J = AbstractC36438HSt.A0J(this, getMeasuredWidth());
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getLayoutParams().width == -1) {
                AbstractC36436HSr.A1A(childAt, childAt.getMeasuredHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, View.MeasureSpec.makeMeasureSpec(iA0J, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            }
        }
    }

    public Snackbar$SnackbarLayout(Context context) {
        super(context, null);
    }
}
