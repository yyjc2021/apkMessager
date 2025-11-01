package com.facebookpay.offsite.models.message;

import com.google.gson.annotations.SerializedName;
import java.util.Date;
import p000X.C18Q;

/* loaded from: classes9.dex */
public class PaymentFulfillmentOption {

    @SerializedName("amount")
    public final PaymentCurrencyAmount amount;

    @SerializedName("dateTimeRangeEnd")
    public final Date dateTimeRangeEnd;

    @SerializedName("dateTimeRangeStart")
    public final Date dateTimeRangeStart;

    /* renamed from: id */
    @SerializedName("id")
    public final String f3838id;

    @SerializedName("label")
    public final String label;

    public PaymentFulfillmentOption(String str, String str2, PaymentCurrencyAmount paymentCurrencyAmount, Date date, Date date2) {
        C18Q.A0W(str, str2, paymentCurrencyAmount);
        this.f3838id = str;
        this.label = str2;
        this.amount = paymentCurrencyAmount;
        this.dateTimeRangeStart = date;
        this.dateTimeRangeEnd = date2;
    }

    public PaymentCurrencyAmount getAmount() {
        return this.amount;
    }

    public Date getDateTimeRangeEnd() {
        return this.dateTimeRangeEnd;
    }

    public Date getDateTimeRangeStart() {
        return this.dateTimeRangeStart;
    }

    public String getId() {
        return this.f3838id;
    }

    public String getLabel() {
        return this.label;
    }
}
