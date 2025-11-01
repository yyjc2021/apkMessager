package com.facebook.messaging.accountrecovery;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbRadioButton;
import p000X.AbstractC165607oQ;
import p000X.ECH;

/* loaded from: classes9.dex */
public class MessengerAccountRecoverySelectionItem extends LinearLayout {
    public TextView A00;
    public TextView A01;
    public FbRadioButton A02;

    public MessengerAccountRecoverySelectionItem(Context context) {
        this(context, null);
    }

    public MessengerAccountRecoverySelectionItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e0707, this);
        this.A01 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b0bef);
        this.A00 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b0beb);
        this.A02 = (FbRadioButton) requireViewById(R.id._name_removed__res_0x7f0b0bee);
    }

    public MessengerAccountRecoverySelectionItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
