package com.facebook.messaging.business.vstacked;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C41932Jry;
import p000X.C43961wV;

/* loaded from: classes8.dex */
public class VStackedCompactItemView extends XMALinearLayout implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(VStackedCompactItemView.class);
    public FbDraweeView A00;
    public C43961wV A01;
    public BetterTextView A02;
    public BetterTextView A03;
    public C41932Jry A04;

    public VStackedCompactItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A04 = (C41932Jry) AbstractC272018e.A05(114987);
        A0E(C01932._name_removed__res_0x7f1e07ff);
        this.A00 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b0a0a);
        this.A03 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b051f);
        this.A02 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b051e);
        this.A01 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b060c);
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.A02.setMaxLines(4 - this.A03.getLineCount());
    }

    public VStackedCompactItemView(Context context) {
        this(context, null, 0);
    }

    public VStackedCompactItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
