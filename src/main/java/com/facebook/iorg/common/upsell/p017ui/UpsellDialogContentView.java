package com.facebook.iorg.common.upsell.p017ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.ECF;
import p000X.ECH;

/* loaded from: classes8.dex */
public class UpsellDialogContentView extends LinearLayout {
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;

    public UpsellDialogContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }

    private void A00() {
        ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e07dd, this);
        this.A03 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17e7);
        this.A01 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17e5);
        this.A02 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17e6);
        this.A00 = ECF.A0D(this, R.id._name_removed__res_0x7f0b17e4);
        setOrientation(1);
        setVisibility(8);
    }

    public UpsellDialogContentView(Context context) {
        super(context);
        A00();
    }
}
