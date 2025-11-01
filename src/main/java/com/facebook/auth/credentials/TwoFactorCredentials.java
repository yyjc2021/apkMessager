package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;

/* loaded from: classes9.dex */
public final class TwoFactorCredentials extends PasswordCredentials {
    public static final Parcelable.Creator CREATOR = L85.A00(25);
    public String A00;
    public String A01;
    public String A02;

    @Override // com.facebook.auth.credentials.PasswordCredentials, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
