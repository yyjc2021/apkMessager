package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class PaymentOffer {

    @SerializedName("code")
    public final String code;

    @SerializedName("label")
    public final String label;

    public PaymentOffer(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.code = str;
        this.label = str2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLabel() {
        return this.label;
    }
}
