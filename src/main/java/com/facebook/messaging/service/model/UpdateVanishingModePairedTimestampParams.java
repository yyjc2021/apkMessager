package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class UpdateVanishingModePairedTimestampParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(27);
    public long A00;
    public ThreadKey A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeLong(this.A00);
    }
}
