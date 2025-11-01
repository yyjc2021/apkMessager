package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R$dimen.C01882;
import p000X.C0CS;

/* loaded from: classes9.dex */
public class CallToActionSummaryView extends PaymentsSecurityInfoView {
    public CallToActionSummaryView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        ((PaymentsSecurityInfoView) this).A01.setTextSize(C0CS.A06(getResources(), C01882._name_removed__res_0x7f190017));
    }

    public CallToActionSummaryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public CallToActionSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
