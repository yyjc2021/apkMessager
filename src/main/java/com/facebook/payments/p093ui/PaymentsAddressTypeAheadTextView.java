package com.facebook.payments.p093ui;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47328MgG;
import p000X.C0M4;
import p000X.C271918d;
import p000X.C48719NNc;
import p000X.HTL;

/* loaded from: classes9.dex */
public class PaymentsAddressTypeAheadTextView extends AddressTypeAheadTextView {
    public C0M4 A00;
    public C48719NNc A01;

    public PaymentsAddressTypeAheadTextView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        C271918d c271918dA0H = AbstractC44814L6t.A0H();
        this.A00 = c271918dA0H;
        HTL htlA0H = AbstractC44810L6p.A0H(c271918dA0H);
        Context context = getContext();
        C48719NNc c48719NNcA1C = htlA0H.A1C(context);
        this.A01 = c48719NNcA1C;
        ((AddressTypeAheadTextView) this).A06.setTextColor(AbstractC36438HSt.A0O(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}}, c48719NNcA1C.A08(), c48719NNcA1C.A05()));
        AbstractC47328MgG.A00(((AddressTypeAheadTextView) this).A06, this.A01, false);
        A0U(ColorStateList.valueOf(AbstractC44815L6u.A0O(context, this.A00).A07()));
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void A0e(boolean z) {
        super.A0e(z);
        C48719NNc c48719NNc = this.A01;
        if (c48719NNc != null) {
            AbstractC47328MgG.A00(((AddressTypeAheadTextView) this).A06, c48719NNc, z);
        }
    }

    public PaymentsAddressTypeAheadTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsAddressTypeAheadTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
