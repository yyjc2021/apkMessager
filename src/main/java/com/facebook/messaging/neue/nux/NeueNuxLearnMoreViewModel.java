package com.facebook.messaging.neue.nux;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class NeueNuxLearnMoreViewModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(56);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeByte(this.A04 ? (byte) 1 : (byte) 0);
        parcel.writeString("CONTACT_IMPORT");
        parcel.writeString(this.A01);
    }
}
