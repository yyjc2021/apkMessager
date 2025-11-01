package com.facebook.payments.transactionhub.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC36435HSq;

/* loaded from: classes8.dex */
public class HubSettingsRowView extends ConstraintLayout {
    public ImageView A00;
    public FbTextView A01;
    public FbTextView A02;

    public HubSettingsRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        View.inflate(context, C01932._name_removed__res_0x7f1e0291, this);
        this.A01 = AbstractC36435HSq.A0z(this, R.id._name_removed__res_0x7f0b1707);
        this.A02 = AbstractC36435HSq.A0z(this, R.id._name_removed__res_0x7f0b1819);
        this.A00 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b0a00);
    }

    public HubSettingsRowView(Context context) {
        super(context);
        A00(context);
    }

    public HubSettingsRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
