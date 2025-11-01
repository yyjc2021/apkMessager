package com.facebook.auth.login.p006ui;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.L85;

/* loaded from: classes9.dex */
public final class AuthFragmentConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(27);
    public Bundle A00;
    public Class A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01.getCanonicalName());
        parcel.writeParcelable(this.A00, i);
    }
}
