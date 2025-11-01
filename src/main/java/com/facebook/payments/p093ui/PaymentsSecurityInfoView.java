package com.facebook.payments.p093ui;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import p000X.AbstractC07540Bh;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.M2J;
import p000X.ViewOnClickListenerC48816NbT;

/* loaded from: classes9.dex */
public class PaymentsSecurityInfoView extends M2J {
    public BetterTextView A00;
    public BetterTextView A01;
    public View A02;
    public BetterTextView A03;

    public PaymentsSecurityInfoView(Context context) {
        super(context);
        A01();
    }

    private void A01() {
        AbstractC44814L6t.A1L(this, C01932._name_removed__res_0x7f1e0629);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1681);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0c67);
        this.A02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06fc);
        this.A03 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b166a);
    }

    public void A0G(Uri uri, Uri uri2) {
        BetterTextView betterTextView = this.A00;
        Preconditions.checkNotNull(uri);
        betterTextView.setVisibility(0);
        ViewOnClickListenerC48816NbT.A00(betterTextView, this, uri, 37);
        this.A02.setVisibility(0);
        BetterTextView betterTextView2 = this.A03;
        Preconditions.checkNotNull(uri2);
        betterTextView2.setVisibility(0);
        ViewOnClickListenerC48816NbT.A00(betterTextView2, this, uri2, 37);
    }

    public PaymentsSecurityInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A01();
    }

    public PaymentsSecurityInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A01();
    }
}
