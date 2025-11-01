package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class PaymentResponseWithAdditionalData {

    @SerializedName("additionalData")
    public final Map additionalData;

    @SerializedName(MessageType$Companion.PAYMENT_RESPONSE)
    public final PaymentResponse paymentResponse;

    public PaymentResponseWithAdditionalData(PaymentResponse paymentResponse, Map map) {
        C24750yX.A0G(paymentResponse, 1);
        this.paymentResponse = paymentResponse;
        this.additionalData = map;
    }

    public final Map getAdditionalData() {
        return this.additionalData;
    }

    public final PaymentResponse getPaymentResponse() {
        return this.paymentResponse;
    }
}
