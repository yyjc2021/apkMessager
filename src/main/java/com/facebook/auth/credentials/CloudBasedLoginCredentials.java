package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EnumC46587MGu;
import p000X.L85;

/* loaded from: classes9.dex */
public final class CloudBasedLoginCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(14);
    public EnumC46587MGu A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeSerializable(this.A00);
    }
}
