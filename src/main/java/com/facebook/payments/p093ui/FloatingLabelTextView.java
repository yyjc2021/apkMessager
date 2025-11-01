package com.facebook.payments.p093ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AbstractC93764aE;

/* loaded from: classes8.dex */
public class FloatingLabelTextView extends CustomLinearLayout {
    public BetterTextView A00;
    public BetterTextView A01;
    public ProgressBar A02;

    public FloatingLabelTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        A0E(C01932._name_removed__res_0x7f1e022b);
        setOrientation(1);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b09e3);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1681);
        this.A02 = (ProgressBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1226);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1R);
            this.A01.setSingleLine(typedArrayObtainStyledAttributes.getBoolean(0, false));
            String strA01 = AbstractC79683n4.A01(getContext(), typedArrayObtainStyledAttributes, 1);
            if (strA01 == null) {
                strA01 = "";
            }
            this.A00.setVisibility(0);
            this.A00.setText(strA01);
            this.A00.setTextSize(0, typedArrayObtainStyledAttributes.getDimension(2, getResources().getDimension(C01882._name_removed__res_0x7f190030)));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setTextColor(int i) {
        this.A01.setTextColor(i);
    }

    public FloatingLabelTextView(Context context) {
        super(context);
        A00(context, null);
    }

    public FloatingLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
