package com.facebook.auth.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;

/* loaded from: classes9.dex */
public final class SuggestedFacebookAccountInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(43);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
