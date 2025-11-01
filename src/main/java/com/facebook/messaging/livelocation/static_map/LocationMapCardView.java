package com.facebook.messaging.livelocation.static_map;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.C24750yX;
import p000X.ECG;

/* loaded from: classes8.dex */
public final class LocationMapCardView extends CustomFrameLayout {
    public TextView A00;
    public TextView A01;
    public TextView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationMapCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        A0T(C01932._name_removed__res_0x7f1e03a2);
        this.A02 = ECG.A08(this, R.id._name_removed__res_0x7f0b1707);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b15d0);
        this.A00 = ECG.A08(this, R.id._name_removed__res_0x7f0b060b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationMapCardView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationMapCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
