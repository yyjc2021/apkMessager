package com.facebook.payments.p2p.messenger.core.thread;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.C45908LmE;
import p000X.C4GG;
import p000X.C58462jc;
import p000X.ECF;
import p000X.HT4;

/* loaded from: classes8.dex */
public class PaymentBubbleThemeView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A01 = CallerContext.A06(PaymentBubbleThemeView.class);
    public FbDraweeView A00;

    public PaymentBubbleThemeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e05a6);
        this.A00 = (FbDraweeView) findViewById(R.id._name_removed__res_0x7f0b10c8);
    }

    public void A0F(C45908LmE c45908LmE) {
        HT4 ht4A0Q;
        HT4 ht4A0J = C18N.A0J(c45908LmE, C58462jc.class, -1408207997, -887331541);
        if (ht4A0J != null) {
            C4GG it = ht4A0J.A0a(-2019381135, C58462jc.class).iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                if ("CHAT_BUBBLE_VIEW".equals(ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerPayThemeAssetTypeEnum", 2129769257)) && (ht4A0Q = ECF.A0Q(ht4A0V, C58462jc.class, 1017057558)) != null) {
                    this.A00.A08(Uri.parse(ht4A0Q.A0n()), A01);
                    return;
                }
            }
        }
        this.A00.setVisibility(8);
    }

    public PaymentBubbleThemeView(Context context) {
        super(context);
        A00();
    }

    public PaymentBubbleThemeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
