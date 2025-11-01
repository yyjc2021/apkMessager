package com.facebook.payments.p2p.general.input;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44814L6t;
import p000X.C0M4;
import p000X.C41962JsX;
import p000X.ECG;
import p000X.J8T;
import p000X.M2J;
import p000X.NOo;
import p000X.NOr;

/* loaded from: classes9.dex */
public class SimplePaymentMethodSecurityInfo extends M2J {
    public C0M4 A00;
    public J8T A01;

    public SimplePaymentMethodSecurityInfo(Context context) throws Resources.NotFoundException {
        super(context);
        A00();
    }

    private void A00() throws Resources.NotFoundException {
        Context context = getContext();
        this.A01 = (J8T) AbstractC272018e.A07(context, 115242);
        this.A00 = AbstractC44814L6t.A0I();
        AbstractC44814L6t.A1L(this, C01932._name_removed__res_0x7f1e072d);
        TextView textViewA08 = ECG.A08(this, R.id._name_removed__res_0x7f0b1401);
        C41962JsX.A01(textViewA08);
        C0M4 c0m4 = this.A00;
        Preconditions.checkNotNull(c0m4);
        boolean zA04 = NOr.A04(c0m4);
        J8T j8t = this.A01;
        Preconditions.checkNotNull(j8t);
        if (zA04) {
            j8t.A01(textViewA08, context.getString(NOo.A02() ? 2132026873 : 2132022700), "[[learn_more_link]]", context.getString(2132022701), "https://www.facebook.com/help/pay?ref=learn_more");
        } else {
            j8t.A00(textViewA08, "[[learn_more_link]]", context.getString(2132033170), AbstractC36434HSp.A00(322), 2132033169);
        }
    }

    public SimplePaymentMethodSecurityInfo(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00();
    }

    public SimplePaymentMethodSecurityInfo(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00();
    }
}
