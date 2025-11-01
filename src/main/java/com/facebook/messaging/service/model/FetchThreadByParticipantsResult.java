package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchThreadByParticipantsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(2);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        parcel.writeParcelableArray((ThreadSummary[]) immutableList.toArray(new ThreadSummary[immutableList.size()]), i);
    }
}
