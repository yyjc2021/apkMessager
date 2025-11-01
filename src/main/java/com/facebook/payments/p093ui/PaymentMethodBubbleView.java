package com.facebook.payments.p093ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0M4;
import p000X.C48719NNc;
import p000X.EnumC41571rt;

/* loaded from: classes9.dex */
public class PaymentMethodBubbleView extends ConstraintLayout {
    public Guideline A00;
    public FbDraweeView A01;
    public GlyphView A02;
    public C0M4 A03;
    public TextWithEntitiesView A04;
    public FbTextView A05;

    public PaymentMethodBubbleView(Context context) throws Resources.NotFoundException {
        super(context);
        A00(context);
    }

    private void A00(Context context) throws Resources.NotFoundException {
        this.A03 = AbstractC44814L6t.A0H();
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0620, this);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
        setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        this.A01 = (FbDraweeView) requireViewById(R.id._name_removed__res_0x7f0b081f);
        this.A05 = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b0820);
        this.A04 = (TextWithEntitiesView) requireViewById(R.id._name_removed__res_0x7f0b081c);
        this.A02 = (GlyphView) requireViewById(R.id._name_removed__res_0x7f0b081e);
        this.A00 = (Guideline) requireViewById(R.id._name_removed__res_0x7f0b16b9);
        C48719NNc c48719NNcA0O = AbstractC44815L6u.A0O(context, this.A03);
        AbstractC165617oR.A11(this.A01, c48719NNcA0O.A0A());
        C48719NNc.A02(this.A05, c48719NNcA0O);
        this.A04.setTextColor(c48719NNcA0O.A09());
        this.A04.setHighlightColor(c48719NNcA0O.A04());
        this.A02.A00(c48719NNcA0O.A09());
        this.A04.A01();
        this.A02.setVisibility(8);
        this.A01.setVisibility(0);
        C48719NNc c48719NNcA0P = AbstractC44815L6u.A0P(this, this.A03);
        AbstractC165617oR.A11(this, C48719NNc.A03(c48719NNcA0P) ? C48719NNc.A00(c48719NNcA0P).Ap2() : AbstractC22353AkE.A03(c48719NNcA0P.A00, EnumC41571rt.A0K));
    }

    public PaymentMethodBubbleView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00(context);
    }

    public PaymentMethodBubbleView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00(context);
    }
}
