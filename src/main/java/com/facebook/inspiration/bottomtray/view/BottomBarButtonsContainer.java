package com.facebook.inspiration.bottomtray.view;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.resources.p103ui.FbFrameLayout;
import p000X.C24750yX;
import p000X.InterfaceC44251KtY;

/* loaded from: classes8.dex */
public final class BottomBarButtonsContainer extends FbFrameLayout {
    public InterfaceC44251KtY A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarButtonsContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        InterfaceC44251KtY interfaceC44251KtY = this.A00;
        if (interfaceC44251KtY != null) {
            interfaceC44251KtY.CDp();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarButtonsContainer(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarButtonsContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarButtonsContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }
}
