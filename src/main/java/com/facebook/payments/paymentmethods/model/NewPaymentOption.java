package com.facebook.payments.paymentmethods.model;

import p000X.ML8;

/* loaded from: classes9.dex */
public abstract class NewPaymentOption implements PaymentOption {
    public ML8 A01() {
        return this instanceof NewTopLevelNetBankingOption ? ML8.NEW_TOP_LEVEL_NET_BANKING : this instanceof NewPayPalOption ? ML8.NEW_PAYPAL : this instanceof NewNetBankingOption ? ML8.NEW_NET_BANKING : this instanceof NewCreditCardOption ? ML8.NEW_CREDIT_CARD : ML8.ALTPAY_ADYEN;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this instanceof AltpayPaymentOption ? ((AltpayPaymentOption) this).A01 : A01().mValue;
    }
}
