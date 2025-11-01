package com.facebook.messaging.business.bizrtc.nux;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.businessrtc.NeueNuxBusinessRTCNuxFragment;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class BusinessRTCNuxView extends CustomLinearLayout implements CallerContextable {
    public NeueNuxBusinessRTCNuxFragment A00;
    public final View.OnClickListener A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final LithoView A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BusinessRTCNuxView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessRTCNuxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A03 = C18N.A0L();
        this.A05 = C273318u.A01(context, 69059);
        this.A04 = C273318u.A00(82124);
        this.A02 = C273318u.A00(67833);
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A06 = lithoView;
        this.A01 = ViewOnClickListenerC34510Gai.A00(this, 10);
        addView(lithoView, new ViewGroup.LayoutParams(-1, -1));
    }

    public /* synthetic */ BusinessRTCNuxView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
