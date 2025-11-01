package com.facebookpay.expresscheckout.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.offsite.models.message.OffsiteShippingType$Companion;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC44815L6u;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class TransactionInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(14);

    @SerializedName("fulfillmentOptions")
    public FulfillmentOptions A00;

    @SerializedName("pickupInfo")
    public PickupInfo A01;

    @SerializedName("appliedPromoCodes")
    public PromoCodeList A02;

    @SerializedName("shippingOptions")
    public ShippingOptions A03;

    @SerializedName("shippingOptionType")
    public Integer A04;

    @SerializedName("countryCode")
    public String A05;

    @SerializedName("currencyCode")
    public String A06;

    @SerializedName("shippingAddressInlineErrorMessage")
    public String A07;

    @SerializedName("lineItems")
    public ArrayList A08;

    @SerializedName("priceItems")
    public ArrayList A09;

    @SerializedName("appliedIncentiveCredentialIds")
    public List A0A;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        ArrayList arrayList = this.A09;
        if (arrayList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA0q = AbstractC44815L6u.A0q(parcel, arrayList);
            while (itA0q.hasNext()) {
                ((PriceInfo) itA0q.next()).writeToParcel(parcel, i);
            }
        }
        ArrayList arrayList2 = this.A08;
        if (arrayList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA0q2 = AbstractC44815L6u.A0q(parcel, arrayList2);
            while (itA0q2.hasNext()) {
                ((PriceInfo) itA0q2.next()).writeToParcel(parcel, i);
            }
        }
        ShippingOptions shippingOptions = this.A03;
        if (shippingOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shippingOptions.writeToParcel(parcel, i);
        }
        FulfillmentOptions fulfillmentOptions = this.A00;
        if (fulfillmentOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            fulfillmentOptions.writeToParcel(parcel, i);
        }
        PromoCodeList promoCodeList = this.A02;
        if (promoCodeList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            promoCodeList.writeToParcel(parcel, i);
        }
        parcel.writeStringList(this.A0A);
        parcel.writeString(this.A07);
        Integer num = this.A04;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            switch (num.intValue()) {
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
        }
        PickupInfo pickupInfo = this.A01;
        if (pickupInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            pickupInfo.writeToParcel(parcel, i);
        }
    }
}
