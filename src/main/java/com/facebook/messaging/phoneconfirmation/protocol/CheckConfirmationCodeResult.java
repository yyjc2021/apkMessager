package com.facebook.messaging.phoneconfirmation.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class CheckConfirmationCodeResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(98);
    public RecoveredAccount A00;
    public RecoveredAccount A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
