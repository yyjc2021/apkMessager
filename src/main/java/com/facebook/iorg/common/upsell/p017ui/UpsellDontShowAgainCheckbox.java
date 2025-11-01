package com.facebook.iorg.common.upsell.p017ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.compat.RedexResourcesCompat;
import p000X.AbstractC165607oQ;
import p000X.ECH;

/* loaded from: classes8.dex */
public class UpsellDontShowAgainCheckbox extends LinearLayout {
    public CheckBox A00;
    public TextView A01;

    public UpsellDontShowAgainCheckbox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }

    private void A00() {
        View viewInflate = ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e07df, this);
        this.A01 = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b17ef);
        CheckBox checkBox = (CheckBox) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b17ee);
        this.A00 = checkBox;
        checkBox.setButtonDrawable(RedexResourcesCompat.getIdentifier(Resources.getSystem(), "btn_check_holo_light", "drawable", "android"));
    }

    public UpsellDontShowAgainCheckbox(Context context) {
        super(context);
        A00();
    }
}
