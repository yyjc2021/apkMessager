package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.payments.p093ui.PaymentsFormFooterView;
import com.facebook.payments.p093ui.PaymentsFormHeaderView;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.CardFormHeaderParams;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.widget.text.BetterTextView;

/* loaded from: classes9.dex */
public final class NwF implements InterfaceC50843OfD {
    public AbstractC48678NGv A00;

    @Override // p000X.InterfaceC50843OfD
    public OS4 ApK(ViewGroup viewGroup, CardFormParams cardFormParams) {
        CardFormCommonParams cardFormCommonParamsAeC = cardFormParams.AeC();
        if (cardFormCommonParamsAeC.cardFormStyleParams.hidePaymentsFormFooterView) {
            return null;
        }
        PaymentsFormFooterView paymentsFormFooterView = new PaymentsFormFooterView(viewGroup.getContext());
        paymentsFormFooterView.A02.A01.setText(2132030187);
        paymentsFormFooterView.A02.A0G(AbstractC93734aB.A0H("https://m.facebook.com/payer_protection"), Uri.parse("https://m.facebook.com/payments_terms"));
        paymentsFormFooterView.A0F(this.A00);
        if (cardFormCommonParamsAeC.fbPaymentCard == null || !cardFormCommonParamsAeC.cardFormStyleParams.showDeleteButton) {
            return paymentsFormFooterView;
        }
        paymentsFormFooterView.A01.setVisibility(0);
        paymentsFormFooterView.A01.A00.setText(2132019800);
        paymentsFormFooterView.A01.setOnClickListener(new ViewOnClickListenerC48816NbT(this, cardFormParams, 32));
        return paymentsFormFooterView;
    }

    @Override // p000X.InterfaceC50843OfD
    public OS4 ArL(ViewGroup viewGroup, CardFormParams cardFormParams) throws Resources.NotFoundException {
        CardFormHeaderParams cardFormHeaderParams;
        int i;
        int i2;
        BetterTextView betterTextView;
        NewCreditCardOption newCreditCardOption = cardFormParams.AeC().newCreditCardOption;
        if (newCreditCardOption == null || (cardFormHeaderParams = newCreditCardOption.mHeader) == null || (cardFormHeaderParams.A01 == null && cardFormHeaderParams.A00 == null)) {
            return null;
        }
        PaymentsFormHeaderView paymentsFormHeaderView = new PaymentsFormHeaderView(viewGroup.getContext());
        C41962JsX.A01(paymentsFormHeaderView);
        String str = cardFormHeaderParams.A01;
        if (str != null) {
            paymentsFormHeaderView.A00.setText(str);
            i = 0;
        } else {
            i = 8;
        }
        paymentsFormHeaderView.A00.setVisibility(i);
        String str2 = cardFormHeaderParams.A00;
        if (str2 != null) {
            paymentsFormHeaderView.A01.setText(str2);
            i2 = 0;
            betterTextView = paymentsFormHeaderView.A01;
        } else {
            i2 = 8;
            betterTextView = paymentsFormHeaderView.A00;
        }
        betterTextView.setVisibility(i2);
        return paymentsFormHeaderView;
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A00 = abstractC48678NGv;
    }
}
