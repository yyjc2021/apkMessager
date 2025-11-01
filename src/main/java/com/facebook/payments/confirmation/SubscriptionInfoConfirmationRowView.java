package com.facebook.payments.confirmation;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36440HSv;
import p000X.C41681s6;
import p000X.HQV;

/* loaded from: classes8.dex */
public class SubscriptionInfoConfirmationRowView extends PaymentsComponentViewGroup implements CallerContextable {
    public C41681s6 A00;
    public LithoView A01;
    public final HQV A02;

    public SubscriptionInfoConfirmationRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A02 = AbstractC36440HSv.A0K();
        this.A00 = AbstractC22352AkD.A0L(context);
        LithoView lithoViewA0k = AbstractC36437HSs.A0k(this);
        this.A01 = lithoViewA0k;
        addView(lithoViewA0k);
    }

    public SubscriptionInfoConfirmationRowView(Context context) {
        super(context);
        this.A02 = AbstractC36440HSv.A0K();
        this.A00 = AbstractC22352AkD.A0L(context);
        LithoView lithoViewA0k = AbstractC36437HSs.A0k(this);
        this.A01 = lithoViewA0k;
        addView(lithoViewA0k);
    }

    public SubscriptionInfoConfirmationRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A02 = AbstractC36440HSv.A0K();
        this.A00 = AbstractC22352AkD.A0L(context);
        LithoView lithoViewA0k = AbstractC36437HSs.A0k(this);
        this.A01 = lithoViewA0k;
        addView(lithoViewA0k);
    }
}
