package com.facebook.platform.server.handler;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;

/* loaded from: classes7.dex */
public final class ParcelableString implements Parcelable {
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
