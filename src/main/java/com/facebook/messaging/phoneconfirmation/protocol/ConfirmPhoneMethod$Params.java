package com.facebook.messaging.phoneconfirmation.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class ConfirmPhoneMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(99);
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
