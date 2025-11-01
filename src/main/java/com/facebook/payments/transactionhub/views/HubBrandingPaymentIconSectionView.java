package com.facebook.payments.transactionhub.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;

/* loaded from: classes8.dex */
public class HubBrandingPaymentIconSectionView extends ConstraintLayout {
    public ImageView A00;
    public ImageView A01;
    public ImageView A02;
    public ImageView A03;
    public ImageView A04;

    public HubBrandingPaymentIconSectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, C01932._name_removed__res_0x7f1e0289, this);
        this.A00 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b10be);
        this.A01 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b10bf);
        this.A02 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b10c0);
        this.A03 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b10c1);
        this.A04 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b10c2);
        AbstractC36436HSr.A0y(context, this.A00, C01892.checkout_acceptance_visa);
        AbstractC36436HSr.A0y(context, this.A01, C01892.checkout_acceptance_mastercard);
        AbstractC36436HSr.A0y(context, this.A04, C01892.payment_paypal_hub);
    }

    public HubBrandingPaymentIconSectionView(Context context) {
        this(context, null);
    }

    public HubBrandingPaymentIconSectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
