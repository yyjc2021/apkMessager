package com.facebook.payments.p093ui.ctabutton;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC272018e;
import p000X.C5EU;
import p000X.InterfaceC44322Kuh;

/* loaded from: classes8.dex */
public class DualTextCtaButtonView extends ConstraintLayout implements InterfaceC44322Kuh {
    public C5EU A00;
    public BetterTextView A01;
    public BetterTextView A02;
    public boolean A03;
    public GlyphView A04;

    public DualTextCtaButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = true;
        A00(context);
    }

    private void A00(Context context) {
        this.A00 = (C5EU) AbstractC272018e.A05(67704);
        View.inflate(context, C01932._name_removed__res_0x7f1e01b5, this);
        this.A01 = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b0358);
        this.A02 = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b035a);
        this.A04 = (GlyphView) findViewById(R.id._name_removed__res_0x7f0b0353);
        CwH();
    }

    @Override // p000X.InterfaceC44322Kuh
    public void CwH() {
        Drawable drawable = getContext().getDrawable(C01903.payments_button_enabled_blue_background);
        if (drawable != null) {
            setBackground(drawable);
        }
    }

    public DualTextCtaButtonView(Context context) {
        super(context);
        this.A03 = true;
        A00(context);
    }

    public DualTextCtaButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = true;
        A00(context);
    }
}
