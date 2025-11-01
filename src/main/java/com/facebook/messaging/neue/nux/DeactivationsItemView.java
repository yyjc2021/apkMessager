package com.facebook.messaging.neue.nux;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;

/* loaded from: classes2.dex */
public class DeactivationsItemView extends CustomFrameLayout {
    public DeactivationsItemView(Context context) {
        this(context, null);
    }

    public DeactivationsItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DeactivationsItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A0T(C01932._name_removed__res_0x7f1e0181);
        TextView textView = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0665);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0X);
        textView.setText(AbstractC79683n4.A01(context2, typedArrayObtainStyledAttributes, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
