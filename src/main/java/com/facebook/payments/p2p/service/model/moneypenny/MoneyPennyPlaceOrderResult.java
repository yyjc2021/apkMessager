package com.facebook.payments.p2p.service.model.moneypenny;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = MoneyPennyPlaceOrderResultDeserializer.class)
/* loaded from: classes9.dex */
public class MoneyPennyPlaceOrderResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(72);

    @JsonProperty("payment_id")
    public String mTransactionId = null;

    public MoneyPennyPlaceOrderResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mTransactionId);
    }
}
