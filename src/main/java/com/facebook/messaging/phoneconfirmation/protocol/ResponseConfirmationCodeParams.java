package com.facebook.messaging.phoneconfirmation.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class ResponseConfirmationCodeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(3);
    public RecoveredAccount A00;
    public RecoveredAccount A01;
    public RequestConfirmationCodeParams A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
