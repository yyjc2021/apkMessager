package com.facebook.inspiration.bottomtray.view;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.widget.CustomFrameLayout;
import p000X.C24750yX;
import p000X.InterfaceC44252KtZ;

/* loaded from: classes8.dex */
public final class InspirationFooterContainer extends CustomFrameLayout {
    public InterfaceC44252KtZ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationFooterContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        InterfaceC44252KtZ interfaceC44252KtZ = this.A00;
        if (interfaceC44252KtZ != null) {
            getMeasuredWidth();
            interfaceC44252KtZ.CDr(getMeasuredHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationFooterContainer(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationFooterContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }
}
