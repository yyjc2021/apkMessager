package com.facebook.payments.transactionhub.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.C0M4;
import p000X.C45801zo;
import p000X.ECG;
import p000X.EnumC41571rt;

/* loaded from: classes8.dex */
public class HubBrandingPromiseInfoSectionRowView extends ConstraintLayout {
    public FbTextView A00;
    public ImageView A01;
    public C0M4 A02;

    public HubBrandingPromiseInfoSectionRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        this.A02 = AbstractC36436HSr.A0c();
        View.inflate(context, C01932._name_removed__res_0x7f1e028b, this);
        this.A01 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b1243);
        this.A00 = AbstractC36435HSq.A0z(this, R.id._name_removed__res_0x7f0b1242);
        this.A01.setImageDrawable(((C45801zo) ECG.A0t(this.A02)).A01(C01892.fb_ic_checkmark_filled_20, AbstractC22353AkE.A03(context, EnumC41571rt.A1q)));
    }

    public HubBrandingPromiseInfoSectionRowView(Context context) {
        super(context);
        A00(context);
    }

    public HubBrandingPromiseInfoSectionRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
