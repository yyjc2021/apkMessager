package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;

/* loaded from: classes9.dex */
public class ReceiptTextItemView extends CustomLinearLayout {
    public BetterTextView A00;
    public BetterTextView A01;

    public ReceiptTextItemView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        AbstractC44814L6t.A1L(this, C01932._name_removed__res_0x7f1e06ba);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1707);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15d0);
    }

    public ReceiptTextItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public ReceiptTextItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
