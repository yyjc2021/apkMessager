package com.facebook.payments.p2p.messenger.core.p091ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.ECG;

/* loaded from: classes8.dex */
public class MessengerPayTitleView extends CustomFrameLayout {
    public TextView A00;
    public TextView A01;

    public MessengerPayTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0T(C01932._name_removed__res_0x7f1e0430);
        this.A00 = ECG.A08(this, R.id._name_removed__res_0x7f0b0e46);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b0e47);
    }

    public MessengerPayTitleView(Context context) {
        super(context);
        A00();
    }

    public MessengerPayTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
