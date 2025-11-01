package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.folders.FolderCounts;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class UpdateFolderCountsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(25);
    public FolderCounts A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
    }
}
