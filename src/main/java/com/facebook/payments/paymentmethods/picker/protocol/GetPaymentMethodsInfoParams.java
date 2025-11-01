package com.facebook.payments.paymentmethods.picker.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.model.PaymentItemType;
import org.json.JSONObject;
import p000X.AbstractC93754aD;
import p000X.C44888LAh;
import p000X.C51T;

/* loaded from: classes9.dex */
public final class GetPaymentMethodsInfoParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(28);
    public Country A00;
    public PaymentItemType A01;
    public String A02;
    public String A03;
    public String A04;
    public JSONObject A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GetPaymentMethodsInfoParams)) {
            return false;
        }
        GetPaymentMethodsInfoParams getPaymentMethodsInfoParams = (GetPaymentMethodsInfoParams) obj;
        if (this.A01 != getPaymentMethodsInfoParams.A01 || this.A02.compareTo(getPaymentMethodsInfoParams.A02) != 0) {
            return false;
        }
        Country country = this.A00;
        Country country2 = getPaymentMethodsInfoParams.A00;
        if (country == null) {
            if (country2 != null) {
                return false;
            }
        } else if (country2 == null || country.toString().compareTo(country2.toString()) != 0) {
            return false;
        }
        JSONObject jSONObject = this.A05;
        JSONObject jSONObject2 = getPaymentMethodsInfoParams.A05;
        if (jSONObject == null) {
            if (jSONObject2 != null) {
                return false;
            }
        } else if (jSONObject2 == null || jSONObject.toString().compareTo(jSONObject2.toString()) != 0) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(AbstractC93754aD.A0s(this.A05));
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A04);
    }
}
