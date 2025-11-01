package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import p000X.C18P;

/* loaded from: classes9.dex */
public final class PaymentCurrencyAmount {

    @SerializedName("currency")
    public final String currency;

    @SerializedName("value")
    public final String value;

    public PaymentCurrencyAmount(String str, String str2) {
        C18P.A1I(str, str2);
        this.currency = str;
        this.value = str2;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getValue() {
        return this.value;
    }
}
