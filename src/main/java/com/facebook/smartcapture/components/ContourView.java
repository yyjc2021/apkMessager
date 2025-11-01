package com.facebook.smartcapture.components;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41984JtF;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class ContourView extends FrameLayout {
    public int A00;
    public int A01;
    public boolean A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final ImageView A06;
    public final ImageView A07;
    public final ImageView A08;
    public final ImageView A09;
    public final TextView A0A;
    public final DarkenedFrameView A0B;
    public final DottedAlignmentView A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContourView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e0154, this);
        this.A0C = (DottedAlignmentView) requireViewById(R.id._name_removed__res_0x7f0b0704);
        this.A0B = (DarkenedFrameView) requireViewById(R.id._name_removed__res_0x7f0b063a);
        this.A08 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bfb);
        this.A09 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bfc);
        this.A06 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bf9);
        this.A07 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0bfa);
        this.A0A = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b17bb);
        Resources resources = getResources();
        this.A03 = AbstractC36436HSr.A01(resources);
        this.A04 = resources.getDimension(C01882._name_removed__res_0x7f190008);
        this.A05 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b90);
        this.A01 = 0;
        this.A00 = 0;
        setAlpha(0.0f);
        this.A02 = true;
    }
}
