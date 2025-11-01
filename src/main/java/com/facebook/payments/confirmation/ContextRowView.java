package com.facebook.payments.confirmation;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomRelativeLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93764aE;
import p000X.C272118f;
import p000X.K4Z;

/* loaded from: classes8.dex */
public class ContextRowView extends CustomRelativeLayout {
    public ImageView A00;
    public BetterTextView A01;
    public BetterTextView A02;
    public final K4Z A03;

    public ContextRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = (K4Z) C272118f.A01(115091);
        A00();
    }

    private void A00() {
        A0D(C01932._name_removed__res_0x7f1e0153);
        this.A00 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b0128);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1707);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b15d0);
    }

    public ContextRowView(Context context) {
        super(context);
        this.A03 = (K4Z) C272118f.A01(115091);
        A00();
    }

    public ContextRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = (K4Z) C272118f.A01(115091);
        A00();
    }
}
