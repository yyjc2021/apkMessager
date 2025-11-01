package com.facebook.messaging.montage.viewer.util;

import android.content.Context;
import android.util.AttributeSet;
import p000X.AbstractC39246IkN;
import p000X.AbstractC93754aD;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class ScrollPositionAwareViewPager extends AbstractC39246IkN {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollPositionAwareViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void A0S(int i, boolean z) {
        boolean zA1U = AbstractC93754aD.A1U(i, A0I());
        super.A0S(i, z);
        if (!zA1U || z) {
            return;
        }
        A0Q(i, 0.0f, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollPositionAwareViewPager(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }
}
