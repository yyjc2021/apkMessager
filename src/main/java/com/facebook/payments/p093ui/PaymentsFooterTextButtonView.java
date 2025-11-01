package com.facebook.payments.p093ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC43441vY;
import p000X.AbstractC93764aE;

/* loaded from: classes9.dex */
public class PaymentsFooterTextButtonView extends PaymentsComponentViewGroup {
    public BetterTextView A00;

    public PaymentsFooterTextButtonView(Context context) {
        super(context);
        A00(context, null);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        setContentView(C01932._name_removed__res_0x7f1e0619);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b035d);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1q);
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            if (color != 0) {
                this.A00.setTextColor(color);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public PaymentsFooterTextButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    public PaymentsFooterTextButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
