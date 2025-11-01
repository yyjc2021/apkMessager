package com.facebook.payments.paymentmethods.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.paymentmethods.model.CreditCard;
import com.facebook.payments.paymentmethods.model.NetBankingMethod;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.base.Platform;
import p000X.AbstractC07540Bh;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C271918d;
import p000X.C48719NNc;
import p000X.C53F;
import p000X.C53G;
import p000X.ECG;
import p000X.HTS;
import p000X.HWR;
import p000X.InterfaceC84623wX;
import p000X.NOr;

/* loaded from: classes9.dex */
public class SimplePaymentMethodView extends HTS implements CallerContextable {
    public TextView A00;
    public TextView A01;
    public FbDraweeView A02;
    public FbDraweeView A03;
    public FbFrameLayout A04;
    public C0M4 A05;

    public SimplePaymentMethodView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        C271918d c271918dA0I = AbstractC44814L6t.A0I();
        this.A05 = AbstractC44814L6t.A0H();
        boolean zA04 = NOr.A04(c271918dA0I);
        int i = C01932._name_removed__res_0x7f1e072e;
        if (zA04) {
            i = C01932._name_removed__res_0x7f1e07d5;
        }
        setContentView(i);
        this.A03 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b10d9);
        this.A02 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b10d5);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b10df);
        this.A00 = ECG.A08(this, R.id._name_removed__res_0x7f0b10dd);
        C48719NNc c48719NNcA0P = AbstractC44815L6u.A0P(this, this.A05);
        this.A04 = (FbFrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b10db);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0a25);
        if (viewFindViewById != null) {
            AbstractC165617oR.A11(viewFindViewById, c48719NNcA0P.A0A());
        }
        C48719NNc.A02(this.A01, c48719NNcA0P);
        this.A01.setTextColor(c48719NNcA0P.A09());
    }

    public void A01(PaymentMethod paymentMethod) {
        FbDraweeView fbDraweeView;
        int i;
        String strA0b;
        String strA0l;
        Context context = getContext();
        Drawable drawableAka = paymentMethod.Aka(context);
        if (drawableAka == null) {
            fbDraweeView = this.A03;
            i = 8;
        } else {
            FbDraweeView fbDraweeView2 = this.A03;
            HWR hwr = new HWR(context.getResources());
            hwr.A05 = drawableAka;
            InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
            hwr.A0B = interfaceC84623wX;
            hwr.A01();
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A07(drawableAka);
            c53gA0E.A0E = interfaceC84623wX;
            fbDraweeView2.A0D(new C53F(c53gA0E));
            fbDraweeView = this.A03;
            i = 0;
        }
        fbDraweeView.setVisibility(i);
        Resources resources = getResources();
        this.A01.setText(paymentMethod.AkG(resources));
        int iOrdinal = paymentMethod.BLQ().ordinal();
        if (iOrdinal != 2) {
            strA0l = iOrdinal != 4 ? iOrdinal != 3 ? "" : ((NetBankingMethod) paymentMethod).A02 : ((PayPalBillingAgreement) paymentMethod).emailId;
        } else {
            CreditCard creditCard = (CreditCard) paymentMethod;
            int i2 = creditCard.BRL() ? 2132021200 : 2132021199;
            try {
                String strAnM = creditCard.AnM();
                String strAnN = creditCard.AnN();
                int length = strAnN.length();
                strA0b = AbstractC10760Rg.A0b(strAnM, strAnN.substring(length - 2, length), '/');
            } catch (IndexOutOfBoundsException unused) {
                strA0b = "";
            }
            strA0l = AbstractC93744aC.A0l(resources, strA0b, i2);
        }
        A02(strA0l);
    }

    public void A02(String str) {
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(str);
        TextView textView = this.A00;
        if (zStringIsNullOrEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        this.A00.setText(str);
        this.A00.setTextColor(AbstractC44815L6u.A0P(this, this.A05).A09());
    }

    public SimplePaymentMethodView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public SimplePaymentMethodView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
