package com.facebook.mqtt.service.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class SubscriptionParcelable implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(14);
    public int A00;
    public String A01 = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
