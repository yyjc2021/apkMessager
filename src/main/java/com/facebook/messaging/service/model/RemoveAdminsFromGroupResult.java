package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class RemoveAdminsFromGroupResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(15);
    public boolean A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
