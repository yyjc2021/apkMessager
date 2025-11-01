package com.facebook.messaging.data.viewdata.threadsettings.groupmembers.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C22441Alg;

/* loaded from: classes6.dex */
public final class GroupMembersThreadSummary implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(82);
    public ThreadSummary A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
    }
}
