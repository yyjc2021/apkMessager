package com.facebookpay.expresscheckout.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.common.models.CurrencyAmount;
import com.facebookpay.offsite.models.message.OffsiteShippingType$Companion;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import p000X.C24750yX;
import p000X.C48761NRv;

@Deprecated(message = "To be replaced with FulfillmentOption")
/* loaded from: classes9.dex */
public final class ShippingOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(12);

    @SerializedName("amount")
    public CurrencyAmount A00;

    @SerializedName("type")
    public Integer A01;

    @SerializedName("description")
    public String A02;

    @SerializedName("id")
    public String A03;

    @SerializedName("label")
    public String A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        switch (this.A01.intValue()) {
            case 1:
                str = OffsiteShippingType$Companion.DELIVERY;
                break;
            case 2:
                str = "PICKUP";
                break;
            default:
                str = "SHIPPING";
                break;
        }
        parcel.writeString(str);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
