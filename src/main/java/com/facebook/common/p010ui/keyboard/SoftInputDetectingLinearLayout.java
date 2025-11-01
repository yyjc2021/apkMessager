package com.facebook.common.p010ui.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C131596Hk;
import p000X.C27801Bb;

/* loaded from: classes4.dex */
public class SoftInputDetectingLinearLayout extends CustomLinearLayout {
    public static final AtomicBoolean A01 = new AtomicBoolean(false);
    public C0M4 A00;

    public SoftInputDetectingLinearLayout(Context context) {
        super(context);
        this.A00 = new C27801Bb(getContext(), 67679);
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!A01.get()) {
            C0M4 c0m4 = this.A00;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            ((C131596Hk) c0m4.get()).A02(this, i2, false);
        }
        super.onMeasure(i, i2);
    }

    public SoftInputDetectingLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = new C27801Bb(getContext(), 67679);
    }
}
