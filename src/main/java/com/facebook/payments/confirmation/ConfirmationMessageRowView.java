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
public class ConfirmationMessageRowView extends M2J {
    public BetterTextView A00;
    public BetterTextView A01;
    public BetterTextView A02;
    public TextWithEntitiesView A03;

    public ConfirmationMessageRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e0142);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0552);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0554);
        this.A03 = (TextWithEntitiesView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c8f);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0558);
        setOrientation(1);
        Resources resources = getResources();
        setPadding(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190020));
    }

    public ConfirmationMessageRowView(Context context) {
        super(context);
        A00();
    }

    public ConfirmationMessageRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
