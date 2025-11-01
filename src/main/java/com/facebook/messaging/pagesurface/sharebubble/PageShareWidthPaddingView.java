package com.facebook.messaging.pagesurface.sharebubble;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class PageShareWidthPaddingView extends View {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageShareWidthPaddingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageShareWidthPaddingView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageShareWidthPaddingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }
}
