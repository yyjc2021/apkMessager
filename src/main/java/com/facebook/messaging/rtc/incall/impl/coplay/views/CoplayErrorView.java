package com.facebook.messaging.rtc.incall.impl.coplay.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CoplayErrorView extends RelativeLayout {
    public LithoView A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayErrorView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoplayErrorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e015a, this);
        this.A00 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b07db);
        setBackground(context.getDrawable(C01903.coplay_gradient_background));
    }

    public /* synthetic */ CoplayErrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
