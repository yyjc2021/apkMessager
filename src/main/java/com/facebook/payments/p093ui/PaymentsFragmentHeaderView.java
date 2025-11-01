package com.facebook.payments.p093ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.C0M4;
import p000X.C48719NNc;
import p000X.ECG;
import p000X.HTL;
import p000X.M2J;

/* loaded from: classes9.dex */
public class PaymentsFragmentHeaderView extends M2J {
    public static final CallerContext A02 = CallerContext.A0B("PaymentsFragmentHeaderView");
    public TextView A00;
    public C0M4 A01;

    public PaymentsFragmentHeaderView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        this.A01 = AbstractC44814L6t.A0H();
        AbstractC44814L6t.A1K(this, C01932._name_removed__res_0x7f1e061f);
        HTL htl = (HTL) ECG.A0t(this.A01);
        Context context = getContext();
        C48719NNc.A01(context, this, htl);
        TextView textViewA08 = ECG.A08(this, R.id._name_removed__res_0x7f0b1680);
        this.A00 = textViewA08;
        C48719NNc.A02(textViewA08, AbstractC44815L6u.A0O(context, this.A01));
    }

    public void setMaxLines(int i) {
        this.A00.setMaxLines(i);
    }

    public PaymentsFragmentHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsFragmentHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
