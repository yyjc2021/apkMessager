package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC93764aE;
import p000X.M2J;

/* loaded from: classes9.dex */
public class PaymentsFormHeaderView extends M2J {
    public BetterTextView A00;
    public BetterTextView A01;

    public PaymentsFormHeaderView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e061c);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b09bc);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15bb);
    }

    public PaymentsFormHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsFormHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
