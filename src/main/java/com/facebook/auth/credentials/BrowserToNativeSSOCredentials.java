package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EnumC46586MGt;
import p000X.L85;

/* loaded from: classes9.dex */
public final class BrowserToNativeSSOCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(12);
    public EnumC46586MGt A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeSerializable(this.A00);
    }
}
