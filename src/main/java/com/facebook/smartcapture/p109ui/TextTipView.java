package com.facebook.smartcapture.p109ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41984JtF;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class TextTipView extends FrameLayout {
    public IdCaptureLogger A00;
    public final ImageView A01;
    public final ProgressBar A02;
    public final TextView A03;
    public final TextView A04;
    public final Map A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        View.inflate(context, C01932._name_removed__res_0x7f1e079f, this);
        AbstractC36436HSr.A0M(this, R.id._name_removed__res_0x7f0b1341).setBackgroundTintList(ColorStateList.valueOf(AbstractC41984JtF.A01(AbstractC93734aB.A0B(this), R.attr._name_removed__res_0x7f040b77)));
        this.A04 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b17bd);
        this.A03 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b17bc);
        this.A01 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0c10);
        ProgressBar progressBar = (ProgressBar) requireViewById(R.id._name_removed__res_0x7f0b10fe);
        this.A02 = progressBar;
        AbstractC41984JtF.A03(context, progressBar, R.attr._name_removed__res_0x7f040b74);
        this.A05 = AnonymousClass001.A0w();
    }
}
