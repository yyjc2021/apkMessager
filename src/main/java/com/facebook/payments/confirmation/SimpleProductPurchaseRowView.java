package com.facebook.payments.confirmation;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93764aE;
import p000X.M2J;

/* loaded from: classes8.dex */
public class SimpleProductPurchaseRowView extends M2J implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A08(SimpleProductPurchaseRowView.class, XplatRemoteAsset.UNKNOWN);
    public FbDraweeView A00;
    public BetterTextView A01;
    public BetterTextView A02;

    public SimpleProductPurchaseRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0E(C01932._name_removed__res_0x7f1e0730);
        setOrientation(1);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0558);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0556);
        FbDraweeView fbDraweeViewA0S = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b0555);
        this.A00 = fbDraweeViewA0S;
        ViewGroup.LayoutParams layoutParams = fbDraweeViewA0S.getLayoutParams();
        Preconditions.checkNotNull(layoutParams);
        layoutParams.width = (AbstractC36437HSs.A0X(this.A00).widthPixels * 3) / 4;
        Resources resources = getResources();
        setPadding(0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009), 0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190020));
    }

    public SimpleProductPurchaseRowView(Context context) {
        super(context);
        A00();
    }

    public SimpleProductPurchaseRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
