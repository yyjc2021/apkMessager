package com.facebook.payments.p2m.attachreceipt.p089ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class PhotoPickerEmptyView extends CustomFrameLayout {
    public final LithoView A00;
    public final BetterTextView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPickerEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e063e);
        this.A00 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07a7);
        this.A01 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b07a8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPickerEmptyView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ PhotoPickerEmptyView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPickerEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
