package com.facebook.auth.protocol.messengeraccountlogin;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Calendar;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes9.dex */
public final class ConfirmedMessengerCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(46);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Calendar A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
        parcel.writeSerializable(this.A05);
    }
}
