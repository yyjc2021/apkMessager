package com.facebook.payments.confirmation;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.widget.text.BetterButton;
import p000X.AbstractC07540Bh;
import p000X.L6L;

/* loaded from: classes8.dex */
public class PrimaryActionPostPurchaseRowView extends PaymentsComponentViewGroup {
    public L6L A00;
    public BetterButton A01;

    public PrimaryActionPostPurchaseRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        setContentView(C01932._name_removed__res_0x7f1e0673);
        this.A01 = (BetterButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1204);
    }

    public PrimaryActionPostPurchaseRowView(Context context) {
        super(context);
        A00();
    }

    public PrimaryActionPostPurchaseRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
