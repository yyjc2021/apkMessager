package com.facebook.common.p010ui.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C131596Hk;
import p000X.ECF;

/* loaded from: classes8.dex */
public class SoftInputDetectingFrameLayout extends CustomFrameLayout {
    public C0M4 A00;

    public SoftInputDetectingFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = ECF.A0U(getContext(), 67679);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
        ((C131596Hk) c0m4.get()).A02(this, i2, false);
        super.onMeasure(i, i2);
    }

    public SoftInputDetectingFrameLayout(Context context) {
        super(context);
        this.A00 = ECF.A0U(getContext(), 67679);
    }

    public SoftInputDetectingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = ECF.A0U(getContext(), 67679);
    }
}
