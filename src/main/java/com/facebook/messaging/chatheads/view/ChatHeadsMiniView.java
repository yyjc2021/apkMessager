package com.facebook.messaging.chatheads.view;

import android.view.View;
import android.view.ViewGroup;
import p000X.EGS;

/* loaded from: classes11.dex */
public class ChatHeadsMiniView extends ViewGroup {
    public int A00;
    public int A01;
    public boolean A02;

    public void A00(boolean z) {
        this.A02 = z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof EGS) {
                ((EGS) childAt).A0Y(!z);
            }
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.A00;
        boolean z2 = this.A02;
        int i6 = this.A01;
        if (z2) {
            i6 = -i6;
        }
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return;
            }
            View childAt = getChildAt(childCount);
            childAt.layout(i5, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            i5 += i6;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        super.onMeasure(i, i2);
    }
}
