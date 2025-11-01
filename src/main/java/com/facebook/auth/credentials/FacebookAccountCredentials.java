package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;

/* loaded from: classes9.dex */
public final class FacebookAccountCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(18);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
