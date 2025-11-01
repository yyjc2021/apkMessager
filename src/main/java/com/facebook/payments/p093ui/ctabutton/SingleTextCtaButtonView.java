package com.facebook.payments.p093ui.ctabutton;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC272018e;
import p000X.C5EU;
import p000X.InterfaceC44322Kuh;

/* loaded from: classes8.dex */
public class SingleTextCtaButtonView extends ConstraintLayout implements InterfaceC44322Kuh {
    public GlyphView A00;
    public BetterTextView A01;
    public ProgressBar A02;
    public C5EU A03;

    public SingleTextCtaButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        this.A03 = (C5EU) AbstractC272018e.A05(67704);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0739, (ViewGroup) this, true);
        this.A01 = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b035b);
        this.A00 = (GlyphView) findViewById(R.id._name_removed__res_0x7f0b0353);
        this.A02 = (ProgressBar) findViewById(R.id._name_removed__res_0x7f0b1226);
        CwH();
        this.A02.setElevation(getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190008));
    }

    public void A05(CharSequence charSequence) {
        this.A01.setText(charSequence);
        setContentDescription(charSequence);
    }

    @Override // p000X.InterfaceC44322Kuh
    public void CwH() {
        Drawable drawable = getContext().getDrawable(C01903.payments_button_enabled_blue_background);
        if (drawable != null) {
            setBackground(drawable);
        }
    }

    public SingleTextCtaButtonView(Context context) {
        super(context);
        A00(context);
    }

    public SingleTextCtaButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
