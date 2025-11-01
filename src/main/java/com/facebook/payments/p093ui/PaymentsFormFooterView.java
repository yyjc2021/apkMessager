package com.facebook.payments.p093ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.SwitchCompat;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC43441vY;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.C41962JsX;
import p000X.M2J;

/* loaded from: classes9.dex */
public final class PaymentsFormFooterView extends M2J {
    public CallToActionSummaryView A00;
    public PaymentsFooterTextButtonView A01;
    public PaymentsSecurityInfoView A02;
    public SwitchCompat A03;
    public BetterTextView A04;
    public BetterTextView A05;

    public PaymentsFormFooterView(Context context) throws Resources.NotFoundException {
        super(context);
        A00(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        AbstractC44814L6t.A1L(this, C01932._name_removed__res_0x7f1e061a);
        this.A02 = (PaymentsSecurityInfoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b08f1);
        this.A03 = (SwitchCompat) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d2f);
        this.A05 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0d2d);
        this.A04 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0681);
        this.A00 = (CallToActionSummaryView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0680);
        this.A01 = (PaymentsFooterTextButtonView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0684);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1r);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            if (z) {
                C41962JsX.A02(this.A02);
                C41962JsX.A02(this.A04);
            } else {
                C41962JsX.A01(this.A02);
                C41962JsX.A01(this.A04);
            }
        }
        C41962JsX.A02(this.A03);
        C41962JsX.A02(this.A05);
        C41962JsX.A02(this.A00);
        C41962JsX.A02(this.A01);
        int currentTextColor = this.A04.getCurrentTextColor();
        for (Drawable drawable : this.A04.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(currentTextColor, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public PaymentsFormFooterView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    public PaymentsFormFooterView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
