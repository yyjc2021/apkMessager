package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchUnreadMessageResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(7);
    public ImmutableMap A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.A00);
    }
}
