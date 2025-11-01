package com.facebook.payments.contactinfo.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class PhoneNumberContactInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(99);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
