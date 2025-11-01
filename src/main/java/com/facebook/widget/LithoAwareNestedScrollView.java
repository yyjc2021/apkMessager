package com.facebook.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;
import p000X.AbstractC186008pI;

/* loaded from: classes6.dex */
public class LithoAwareNestedScrollView extends NestedScrollView {
    public LithoAwareNestedScrollView(Context context) {
        super(context, null);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC186008pI.A00(this);
    }

    public LithoAwareNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LithoAwareNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
