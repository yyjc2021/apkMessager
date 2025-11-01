package com.facebook.payments.cart.p086ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PriceTableRowView;
import com.facebook.payments.p093ui.ctabutton.PrimaryCtaButtonView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC44814L6t;
import p000X.AbstractC46369Lyd;
import p000X.C41601rw;
import p000X.M2J;

/* loaded from: classes9.dex */
public class PaymentsCartFooterView extends M2J {
    public PriceTableRowView A00;
    public PrimaryCtaButtonView A01;

    public PaymentsCartFooterView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        AbstractC44814L6t.A1L(this, C01932._name_removed__res_0x7f1e0617);
        AbstractC165617oR.A11(this, C41601rw.A02.A00(getContext()));
        PrimaryCtaButtonView primaryCtaButtonView = (PrimaryCtaButtonView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0604);
        this.A01 = primaryCtaButtonView;
        primaryCtaButtonView.A0U();
        PrimaryCtaButtonView primaryCtaButtonView2 = this.A01;
        ((AbstractC46369Lyd) primaryCtaButtonView2).A02.setAlpha(1.0f);
        ((AbstractC46369Lyd) primaryCtaButtonView2).A00.setVisibility(8);
        this.A00 = (PriceTableRowView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b15d8);
    }

    public PaymentsCartFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsCartFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
