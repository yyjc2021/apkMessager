package com.facebook.payments.paymentmethods.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R$drawable.C01892;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C44888LAh;
import p000X.ML4;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = BankAccountDeserializer.class)
/* loaded from: classes9.dex */
public class BankAccount implements PaymentMethod {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(10);

    @JsonProperty("id")
    public String mId = null;

    @JsonProperty("bank_name")
    public String bankName = null;

    @JsonProperty("last_four_account_number")
    public String lastFourAccountNumber = null;

    @JsonProperty("last_four_routing_number")
    public String lastFourRoutingNumber = null;

    @JsonIgnore
    public BankAccount() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        return StringFormatUtil.formatStrLocaleSafe("%s \u2022%s", this.bankName, this.lastFourAccountNumber);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return context.getDrawable(C01892.rectangular_bank);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return this.mId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.bankName);
        parcel.writeString(this.lastFourAccountNumber);
        parcel.writeString(this.lastFourRoutingNumber);
    }
}
