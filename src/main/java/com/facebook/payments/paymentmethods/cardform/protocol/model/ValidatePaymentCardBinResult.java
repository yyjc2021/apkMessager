package com.facebook.payments.paymentmethods.cardform.protocol.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ValidatePaymentCardBinResultDeserializer.class)
/* loaded from: classes9.dex */
public class ValidatePaymentCardBinResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(5);

    @JsonProperty("id")
    public String mCardBinId = null;

    public ValidatePaymentCardBinResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCardBinId);
    }
}
