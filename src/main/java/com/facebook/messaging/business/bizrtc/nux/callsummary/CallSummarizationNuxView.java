package com.facebook.messaging.business.bizrtc.nux.callsummary;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.litho.LithoView;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.C24750yX;

/* loaded from: classes7.dex */
public final class CallSummarizationNuxView extends CustomLinearLayout {
    public final LithoView A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallSummarizationNuxView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallSummarizationNuxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A00 = lithoView;
        addView(lithoView, -1, -1);
    }

    public /* synthetic */ CallSummarizationNuxView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
