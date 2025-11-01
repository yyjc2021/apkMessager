package com.facebook.iorg.common.upsell.p017ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;

/* loaded from: classes10.dex */
public class UpsellDialogButton extends FbRelativeLayout {
    public ProgressBar A00;
    public TextView A01;

    public UpsellDialogButton(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C01932._name_removed__res_0x7f1e07dc, this);
        this.A01 = (TextView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b17e2);
        this.A00 = (ProgressBar) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b17e1);
    }

    public void setTextColor(int i) {
        this.A01.setTextColor(i);
    }

    public UpsellDialogButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
