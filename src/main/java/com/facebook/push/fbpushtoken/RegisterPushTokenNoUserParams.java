package com.facebook.push.fbpushtoken;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C06D;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RegisterPushTokenNoUserParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(20);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public RegisterPushTokenNoUserParams(Parcel parcel) {
        String string = parcel.readString();
        C06D.A02(string);
        this.A04 = string;
        String string2 = parcel.readString();
        C06D.A02(string2);
        this.A03 = string2;
        String string3 = parcel.readString();
        C06D.A02(string3);
        this.A00 = string3;
        String string4 = parcel.readString();
        C06D.A02(string4);
        this.A01 = string4;
        String string5 = parcel.readString();
        C06D.A02(string5);
        this.A02 = string5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
