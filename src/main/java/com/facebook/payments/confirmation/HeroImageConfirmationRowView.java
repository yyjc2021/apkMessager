package com.facebook.payments.confirmation;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import p000X.AbstractC07540Bh;

/* loaded from: classes9.dex */
public class HeroImageConfirmationRowView extends PaymentsComponentViewGroup implements CallerContextable {
    public static final CallerContext A01 = CallerContext.A08(HeroImageConfirmationRowView.class, XplatRemoteAsset.UNKNOWN);
    public FbDraweeView A00;

    public HeroImageConfirmationRowView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        setContentView(C01932._name_removed__res_0x7f1e027f);
        this.A00 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11e8);
    }

    public HeroImageConfirmationRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public HeroImageConfirmationRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
