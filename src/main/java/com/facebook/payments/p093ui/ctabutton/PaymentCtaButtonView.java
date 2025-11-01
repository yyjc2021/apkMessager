package com.facebook.payments.p093ui.ctabutton;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;
import p000X.InterfaceC44322Kuh;

/* loaded from: classes8.dex */
public class PaymentCtaButtonView extends ConstraintLayout {
    public DualTextCtaButtonView A00;
    public InterfaceC44322Kuh A01;
    public SingleTextCtaButtonView A02;
    public View A03;
    public ProgressBar A04;

    public PaymentCtaButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05fb, (ViewGroup) this, true);
        this.A02 = (SingleTextCtaButtonView) findViewById(R.id._name_removed__res_0x7f0b0073);
        this.A00 = (DualTextCtaButtonView) findViewById(R.id._name_removed__res_0x7f0b0061);
        this.A04 = (ProgressBar) findViewById(R.id._name_removed__res_0x7f0b10d1);
        this.A03 = findViewById(R.id._name_removed__res_0x7f0b0448);
        this.A01 = this.A00;
        this.A02.setVisibility(8);
        this.A00.setVisibility(0);
        ProgressBar progressBar = this.A04;
        Resources resources = getResources();
        progressBar.setElevation(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190008));
        this.A03.setElevation(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190008));
        AbstractC36435HSq.A1S(this);
        AbstractC36440HSv.A0m(getContext(), this, C01903.payments_button_enabled_blue_background);
        this.A01.CwH();
    }

    public PaymentCtaButtonView(Context context) {
        super(context);
        A00(context);
    }

    public PaymentCtaButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
