package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MontageBucketLooperLoggingItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(82);
    public int A00;
    public int A01;
    public int A02;
    public long A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
    }
}
