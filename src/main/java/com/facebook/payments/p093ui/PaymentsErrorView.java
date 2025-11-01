package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C45801zo;
import p000X.ECG;
import p000X.EnumC41571rt;
import p000X.M2J;

/* loaded from: classes9.dex */
public class PaymentsErrorView extends M2J implements CallerContextable {
    public BetterTextView A00;
    public ImageView A01;
    public C0M4 A02;

    public PaymentsErrorView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        this.A02 = C271818c.A00(67699);
        AbstractC44814L6t.A1K(this, C01932._name_removed__res_0x7f1e0618);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0694);
        ImageView imageView = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a1d);
        this.A01 = imageView;
        imageView.setImageDrawable(((C45801zo) ECG.A0t(this.A02)).A01(C01903.fb_ic_caution_triangle_20, AbstractC22353AkE.A03(this.A01.getContext(), EnumC41571rt.A0z)));
    }

    public PaymentsErrorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
