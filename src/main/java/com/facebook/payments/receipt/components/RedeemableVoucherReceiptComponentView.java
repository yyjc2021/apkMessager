package com.facebook.payments.receipt.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC93764aE;

/* loaded from: classes9.dex */
public class RedeemableVoucherReceiptComponentView extends CustomLinearLayout {
    public View A00;
    public View A01;
    public Button A02;
    public FbDraweeView A03;
    public BetterTextView A04;
    public BetterTextView A05;
    public TextWithEntitiesView A06;
    public TextWithEntitiesView A07;
    public TextWithEntitiesView A08;

    public RedeemableVoucherReceiptComponentView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e060b);
        this.A03 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b188b);
        this.A05 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b188d);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b188c);
        this.A04 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b188a);
        this.A07 = (TextWithEntitiesView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1887);
        this.A06 = (TextWithEntitiesView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1886);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1889);
        this.A08 = (TextWithEntitiesView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1888);
        this.A02 = (Button) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1885);
    }

    public RedeemableVoucherReceiptComponentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public RedeemableVoucherReceiptComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
