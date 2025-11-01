package com.facebookpay.common.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.fbpay.ptt.interfaces.SerializedName;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class CurrencyAmount implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(3);

    @SerializedName("currency")
    public String A00;

    @SerializedName("value")
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CurrencyAmount)) {
            return false;
        }
        CurrencyAmount currencyAmount = (CurrencyAmount) obj;
        return C24750yX.areEqual(this.A00, currencyAmount.A00) && C24750yX.areEqual(this.A01, currencyAmount.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
