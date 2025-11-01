package com.facebook.payments.p2p.awareness;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC07540Bh;
import p000X.C06I;
import p000X.C272118f;
import p000X.K07;

/* loaded from: classes8.dex */
public class PaymentAwarenessLearnMoreFooterView extends CustomLinearLayout {
    public C06I A00;

    public PaymentAwarenessLearnMoreFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        this.A00 = (C06I) C272118f.A01(3);
        A0E(C01932._name_removed__res_0x7f1e05f5);
        K07.A01(AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c67), this, 30);
    }

    public PaymentAwarenessLearnMoreFooterView(Context context) {
        super(context);
        A00();
    }

    public PaymentAwarenessLearnMoreFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
