package com.facebook.browser.lite.extensions.bondishareablecomponent;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class BondiFiveStarRatingDisplay extends LinearLayout {
    public FbTextView A00;
    public BondiFiveStarRatingDisplayStar[] A01;

    public BondiFiveStarRatingDisplay(Context context) {
        super(context);
        A00();
    }

    private final void A00() {
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e00b4, this);
        this.A01 = new BondiFiveStarRatingDisplayStar[]{(BondiFiveStarRatingDisplayStar) requireViewById(R.id._name_removed__res_0x7f0b028c), (BondiFiveStarRatingDisplayStar) requireViewById(R.id._name_removed__res_0x7f0b028d), (BondiFiveStarRatingDisplayStar) requireViewById(R.id._name_removed__res_0x7f0b028e), (BondiFiveStarRatingDisplayStar) requireViewById(R.id._name_removed__res_0x7f0b028f), (BondiFiveStarRatingDisplayStar) requireViewById(R.id._name_removed__res_0x7f0b0290)};
        FbTextView fbTextViewA0P = AbstractC44813L6s.A0P(this, R.id._name_removed__res_0x7f0b028b);
        this.A00 = fbTextViewA0P;
        if (fbTextViewA0P == null) {
            C24750yX.A0O("ratingDisplayText");
            throw C0RU.createAndThrow();
        }
        AbstractC44815L6u.A0s(AbstractC93734aB.A0B(this), fbTextViewA0P);
    }

    public BondiFiveStarRatingDisplay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
