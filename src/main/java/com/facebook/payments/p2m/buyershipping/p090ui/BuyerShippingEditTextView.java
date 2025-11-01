package com.facebook.payments.p2m.buyershipping.p090ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.ECK;
import p000X.SY2;

/* loaded from: classes8.dex */
public final class BuyerShippingEditTextView extends PaymentFormEditTextView {
    public MigColorScheme A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyerShippingEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0h();
        A0n();
    }

    private final MigColorScheme A00() {
        MigColorScheme migColorSchemeA0W = this.A00;
        if (migColorSchemeA0W == null) {
            migColorSchemeA0W = AbstractC36439HSu.A0W(this);
        }
        this.A00 = migColorSchemeA0W;
        C24750yX.A0K(migColorSchemeA0W, "null cannot be cast to non-null type com.facebook.mig.scheme.interfaces.MigColorScheme");
        return migColorSchemeA0W;
    }

    public final void A0n() {
        int iBHB = A00().BHB();
        int iBOc = A00().BOc();
        int i = C01903.buyershipping_darkmode_tetra_textview_background;
        if (iBHB == iBOc) {
            i = C01903.buyershipping_tetra_textview_background;
        }
        setBackgroundResource(i);
    }

    public final void A0o() {
        int iBHB = A00().BHB();
        int iBOc = A00().BOc();
        int i = C01903.buyershipping_darkmode_tetra_textview_error_background;
        if (iBHB == iBOc) {
            i = C01903.buyershipping_tetra_textview_error_background;
        }
        setBackgroundResource(i);
    }

    public final void A0p() {
        Drawable drawableA03 = AbstractC36438HSt.A0b().A03(AbstractC93734aB.A0B(this), SY2.A56);
        AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableA03, A00().Ajl());
        A0V(drawableA03);
        A0d(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyerShippingEditTextView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ BuyerShippingEditTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyerShippingEditTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
