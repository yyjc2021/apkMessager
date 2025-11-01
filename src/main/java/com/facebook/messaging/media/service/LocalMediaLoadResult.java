package com.facebook.messaging.media.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class LocalMediaLoadResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(1);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.A00);
    }
}
