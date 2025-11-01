package com.facebook.messaging.sharing.broadcastflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.GUZ;

/* loaded from: classes7.dex */
public enum BatchOperationState implements Parcelable {
    NONE,
    IN_PROGRESS;

    public static final Parcelable.Creator CREATOR = GUZ.A01(60);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this);
    }
}
