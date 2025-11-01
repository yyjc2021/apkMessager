package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FacebookCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(19);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    public FacebookCredentials(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z) {
        this.A07 = str;
        this.A06 = str2;
        this.A00 = str3;
        this.A01 = str4;
        this.A03 = str5;
        this.A05 = str6;
        this.A04 = str7;
        this.A08 = str8;
        this.A02 = str9;
        this.A09 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A09 ? 1 : 0);
    }
}
