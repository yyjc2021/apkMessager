package com.facebook.payments.p093ui;

import android.view.ViewGroup;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0M4;
import p000X.C48719NNc;
import p000X.EnumC41571rt;
import p000X.M2J;

/* loaded from: classes9.dex */
public final class PaymentsDividerView extends M2J {
    public C0M4 A00;

    public static void A00(PaymentsDividerView paymentsDividerView) {
        paymentsDividerView.A00 = AbstractC44814L6t.A0H();
        paymentsDividerView.setOrientation(1);
        paymentsDividerView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, paymentsDividerView.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19001e)));
        C48719NNc c48719NNcA0P = AbstractC44815L6u.A0P(paymentsDividerView, paymentsDividerView.A00);
        AbstractC165617oR.A11(paymentsDividerView, C48719NNc.A03(c48719NNcA0P) ? C48719NNc.A00(c48719NNcA0P).Aw9() : AbstractC22353AkE.A03(c48719NNcA0P.A00, EnumC41571rt.A0f));
    }
}
