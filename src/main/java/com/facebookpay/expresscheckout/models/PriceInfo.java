package com.facebookpay.expresscheckout.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebookpay.common.models.CurrencyAmount;
import com.google.gson.annotations.SerializedName;
import p000X.AbstractC36441HSw;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C48761NRv;
import p000X.EnumC46602MHk;
import p000X.MHT;

/* loaded from: classes9.dex */
public final class PriceInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(10);

    @SerializedName("amount")
    public CurrencyAmount A00;

    @SerializedName("status")
    public MHT A01;

    @SerializedName("type")
    public EnumC46602MHk A02;

    @SerializedName("quantity")
    public Integer A03;

    @SerializedName("iconUrl")
    public String A04;

    @SerializedName("metadata")
    public String A05;

    @SerializedName("primaryLabel")
    public String A06;

    @SerializedName("secondaryLabel")
    public String A07;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A06);
        AbstractC36441HSw.A0P(parcel, this.A02);
        AbstractC36441HSw.A0P(parcel, this.A01);
        C18P.A0y(parcel, this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
    }
}
