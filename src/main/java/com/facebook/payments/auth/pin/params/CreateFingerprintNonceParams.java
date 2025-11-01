package com.facebook.payments.auth.pin.params;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CreateFingerprintNonceParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(52);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
