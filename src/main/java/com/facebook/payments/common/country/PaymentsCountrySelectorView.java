package com.facebook.payments.common.country;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.google.common.base.Preconditions;
import p000X.AbstractC272018e;
import p000X.AbstractC44814L6t;
import p000X.C48045Msf;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class PaymentsCountrySelectorView extends PaymentFormEditTextView {
    public C48045Msf A00;

    public PaymentsCountrySelectorView(Context context) {
        super(context, null);
        A00();
    }

    private void A00() {
        this.A00 = (C48045Msf) AbstractC272018e.A05(132269);
        AbstractC44814L6t.A12(getResources(), this, 2132021075);
        C48045Msf c48045Msf = this.A00;
        Preconditions.checkNotNull(c48045Msf);
        c48045Msf.A01 = this;
        ViewOnClickListenerC48815NbS.A01(this, c48045Msf, 25);
    }

    public PaymentsCountrySelectorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsCountrySelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
