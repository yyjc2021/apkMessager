package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class PaymentDistance {

    @SerializedName("unit")
    public final String unit;

    @SerializedName("value")
    public final double value;

    public PaymentDistance(double d, String str) {
        C24750yX.A0G(str, 2);
        this.value = d;
        this.unit = str;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final double getValue() {
        return this.value;
    }
}
