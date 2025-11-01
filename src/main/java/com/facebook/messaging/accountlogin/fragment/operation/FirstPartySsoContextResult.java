package com.facebook.messaging.accountlogin.fragment.operation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.HVy;

/* loaded from: classes9.dex */
public final class FirstPartySsoContextResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(23);
    public int[] A00;
    public int[] A01;
    public int[] A02;
    public int[] A03;
    public int[] A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.A00);
    }
}
