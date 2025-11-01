package com.facebook.payments.p2p.messenger.core.thread;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.C58462jc;
import p000X.ECF;
import p000X.HT4;

/* loaded from: classes8.dex */
public class PaymentBubbleMediaView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A01 = CallerContext.A06(PaymentBubbleMediaView.class);
    public FbDraweeView A00;

    public PaymentBubbleMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e05a5);
        this.A00 = (FbDraweeView) findViewById(R.id._name_removed__res_0x7f0b10c6);
    }

    public void A0F(C58462jc c58462jc) {
        String strA0n;
        HT4 ht4A0Q = ECF.A0Q(c58462jc, C58462jc.class, 1742586072);
        if (ht4A0Q == null || (strA0n = ht4A0Q.A0n()) == null) {
            this.A00.setVisibility(8);
        } else {
            this.A00.A08(Uri.parse(strA0n), A01);
        }
    }

    public PaymentBubbleMediaView(Context context) {
        super(context);
        A00();
    }

    public PaymentBubbleMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
