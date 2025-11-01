package com.facebook.browser.lite.extensions.bondishareablecomponent;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes9.dex */
public final class BondiFiveStarRatingDisplayStar extends LinearLayout {
    public GlyphButton A00;

    public BondiFiveStarRatingDisplayStar(Context context) {
        super(context);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e00b5, this);
        this.A00 = (GlyphButton) requireViewById(R.id._name_removed__res_0x7f0b0292);
    }

    public BondiFiveStarRatingDisplayStar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e00b5, this);
        this.A00 = (GlyphButton) requireViewById(R.id._name_removed__res_0x7f0b0292);
    }
}
