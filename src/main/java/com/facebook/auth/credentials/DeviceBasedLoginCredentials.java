package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EnumC46588MGv;
import p000X.L85;

/* loaded from: classes9.dex */
public final class DeviceBasedLoginCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(17);
    public EnumC46588MGv A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeSerializable(this.A00);
    }
}
