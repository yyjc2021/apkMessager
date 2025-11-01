package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.google.common.collect.ImmutableList;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchThreadMetadataResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(5);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelableArray((ThreadMetadata[]) this.A00.toArray(new ThreadMetadata[0]), i);
    }
}
