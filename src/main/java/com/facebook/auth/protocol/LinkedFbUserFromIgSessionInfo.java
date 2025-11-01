package com.facebook.auth.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;

/* loaded from: classes9.dex */
public final class LinkedFbUserFromIgSessionInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(40);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A06 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
    }
}
