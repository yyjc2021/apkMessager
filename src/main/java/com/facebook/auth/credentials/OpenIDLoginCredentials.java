package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.openidconnect.model.OpenIDCredential;
import p000X.L85;
import p000X.MGw;

/* loaded from: classes9.dex */
public final class OpenIDLoginCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(21);
    public MGw A00;
    public OpenIDCredential A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A01, 0);
        parcel.writeSerializable(this.A00);
    }
}
