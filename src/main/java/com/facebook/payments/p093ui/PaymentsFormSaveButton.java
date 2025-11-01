package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93764aE;
import p000X.HTS;
import p000X.InterfaceC44141Krl;

/* loaded from: classes8.dex */
public class PaymentsFormSaveButton extends HTS implements InterfaceC44141Krl {
    public BetterTextView A00;

    public PaymentsFormSaveButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        setContentView(C01932._name_removed__res_0x7f1e061d);
        BetterTextView betterTextViewA0P = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0f50);
        this.A00 = betterTextViewA0P;
        AbstractC36435HSq.A1S(betterTextViewA0P);
    }

    public PaymentsFormSaveButton(Context context) {
        super(context);
        A00();
    }

    public PaymentsFormSaveButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
