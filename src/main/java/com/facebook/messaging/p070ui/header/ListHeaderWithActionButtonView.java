package com.facebook.messaging.p070ui.header;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.C24750yX;
import p000X.ECG;

/* loaded from: classes8.dex */
public final class ListHeaderWithActionButtonView extends CustomLinearLayout {
    public final TextView A00;
    public final TextView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListHeaderWithActionButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        setOrientation(0);
        A0E(C01932._name_removed__res_0x7f1e038a);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b0c94);
        this.A00 = ECG.A08(this, R.id._name_removed__res_0x7f0b0c93);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListHeaderWithActionButtonView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListHeaderWithActionButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
