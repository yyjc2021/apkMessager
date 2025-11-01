package com.facebook.iorg.common.upsell.p017ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.picassolike.PicassoLikeViewStub;
import p000X.AbstractC272018e;
import p000X.ECH;
import p000X.K4U;

/* loaded from: classes8.dex */
public class UpsellDialogExtraTitleBarView extends LinearLayout {
    public View A00;
    public K4U A01;

    public UpsellDialogExtraTitleBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }

    private void A00() {
        this.A01 = (K4U) AbstractC272018e.A05(114832);
        ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e07de, this);
        this.A00 = ((PicassoLikeViewStub) requireViewById(R.id._name_removed__res_0x7f0b17ed)).A00();
    }

    public UpsellDialogExtraTitleBarView(Context context) {
        super(context);
        A00();
    }
}
