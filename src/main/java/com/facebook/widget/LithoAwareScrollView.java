package com.facebook.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import p000X.AbstractC186008pI;

/* loaded from: classes8.dex */
public class LithoAwareScrollView extends ScrollView {
    public LithoAwareScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AbstractC186008pI.A00(this);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC186008pI.A00(this);
    }

    public LithoAwareScrollView(Context context) {
        super(context);
    }

    public LithoAwareScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
