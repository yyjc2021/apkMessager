package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import p000X.C18P;

/* loaded from: classes9.dex */
public final class PaymentError {

    @SerializedName("code")
    public final String code;

    @SerializedName("message")
    public final String message;

    public PaymentError(String str, String str2) {
        C18P.A1I(str, str2);
        this.code = str;
        this.message = str2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }
}
