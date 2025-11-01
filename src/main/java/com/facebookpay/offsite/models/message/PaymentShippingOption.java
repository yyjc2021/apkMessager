package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C18N;
import p000X.C18Q;

@Deprecated(message = "To be replaced with PaymentFulfillmentOption")
/* loaded from: classes9.dex */
public final class PaymentShippingOption {

    @SerializedName("amount")
    public final PaymentCurrencyAmount amount;

    /* renamed from: id */
    @SerializedName("id")
    public final String f3839id;

    @SerializedName("label")
    public final String label;

    @SerializedName("secondaryLabel")
    public final String secondaryLabel;

    @SerializedName("selected")
    public final Boolean selected;

    public PaymentShippingOption(String str, String str2, PaymentCurrencyAmount paymentCurrencyAmount, Boolean bool, String str3) {
        C18Q.A0W(str, str2, paymentCurrencyAmount);
        this.f3839id = str;
        this.label = str2;
        this.amount = paymentCurrencyAmount;
        this.selected = bool;
        this.secondaryLabel = str3;
    }

    public final PaymentCurrencyAmount getAmount() {
        return this.amount;
    }

    public final String getId() {
        return this.f3839id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSecondaryLabel() {
        return this.secondaryLabel;
    }

    public final Boolean getSelected() {
        return this.selected;
    }

    public /* synthetic */ PaymentShippingOption(String str, String str2, PaymentCurrencyAmount paymentCurrencyAmount, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, paymentCurrencyAmount, (i & 8) != 0 ? C18N.A0g() : bool, (i & 16) != 0 ? null : str3);
    }
}
