package com.facebook.payments.receipt.components;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import p000X.AbstractC07540Bh;
import p000X.C0RG;
import p000X.LTE;
import p000X.M2B;
import p000X.OUV;

/* loaded from: classes9.dex */
public class ReceiptListView extends M2B implements OUV {
    public LinearLayout A00;
    public ListView A01;
    public LTE A02;
    public LoadingIndicatorView A03;

    public ReceiptListView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        A0T(C01932._name_removed__res_0x7f1e06b9);
        this.A03 = (LoadingIndicatorView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cc9);
        this.A01 = (ListView) AbstractC07540Bh.A02(this, android.R.id.list);
        this.A00 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b08be);
    }

    @Override // p000X.OUV
    public void BSX() {
        this.A01.setAlpha(1.0f);
        LoadingIndicatorView.A01(this.A03, C0RG.A0C, false);
    }

    public ReceiptListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public ReceiptListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
