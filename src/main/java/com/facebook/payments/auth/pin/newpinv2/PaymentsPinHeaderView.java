package com.facebook.payments.auth.pin.newpinv2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC44813L6s;

/* loaded from: classes9.dex */
public class PaymentsPinHeaderView extends ConstraintLayout {
    public FbButton A00;
    public FbTextView A01;
    public FbTextView A02;

    public PaymentsPinHeaderView(Context context) {
        super(context);
        A00(context);
    }

    private void A00(Context context) {
        View.inflate(context, C01932._name_removed__res_0x7f1e0622, this);
        this.A02 = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b1707);
        this.A01 = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b15d0);
        this.A00 = (FbButton) requireViewById(R.id._name_removed__res_0x7f0b0057);
    }

    public PaymentsPinHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    public PaymentsPinHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
