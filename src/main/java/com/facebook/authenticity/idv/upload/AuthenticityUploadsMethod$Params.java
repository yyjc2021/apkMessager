package com.facebook.authenticity.idv.upload;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes9.dex */
public final class AuthenticityUploadsMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(49);
    public long A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
        Long l = this.A01;
        parcel.writeLong(l != null ? l.longValue() : -1L);
    }
}
