package com.facebook.fblibraries.fblogin;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44810L6p;

/* loaded from: classes10.dex */
public final class InstagramSSOSessionInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(83);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeByte(this.A06 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A05 ? (byte) 1 : (byte) 0);
    }
}
