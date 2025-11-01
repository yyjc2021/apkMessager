package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EnumC46591MGz;
import p000X.L85;

/* loaded from: classes9.dex */
public final class NonceCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(20);
    public EnumC46591MGz A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A09);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A03);
    }
}
