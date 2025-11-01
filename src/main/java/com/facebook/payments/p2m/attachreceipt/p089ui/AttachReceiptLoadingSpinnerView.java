package com.facebook.payments.p2m.attachreceipt.p089ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class AttachReceiptLoadingSpinnerView extends CustomLinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachReceiptLoadingSpinnerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0E(C01932._name_removed__res_0x7f1e039c);
        setOrientation(1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachReceiptLoadingSpinnerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ AttachReceiptLoadingSpinnerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachReceiptLoadingSpinnerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
