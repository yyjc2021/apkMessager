package com.facebook.payments.confirmation;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC93764aE;
import p000X.M2J;

/* loaded from: classes8.dex */
public class ConfirmationConfigurationComponentRowView extends M2J {
    public BetterTextView A00;
    public TextWithEntitiesView A01;

    public ConfirmationConfigurationComponentRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e0140);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1707);
        this.A01 = (TextWithEntitiesView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b15d0);
        setOrientation(1);
        Resources resources = getResources();
        setPadding(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009), resources.getDimensionPixelSize(2132344837), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009), resources.getDimensionPixelSize(2132344837));
    }

    public ConfirmationConfigurationComponentRowView(Context context) {
        super(context);
        A00();
    }

    public ConfirmationConfigurationComponentRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
