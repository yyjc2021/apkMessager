package com.facebook.messaging.inbox2.activenow.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.C18O;
import p000X.ELt;

/* loaded from: classes4.dex */
public final class GroupPresenceInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(51);
    public final ThreadSummary A00;
    public final ImmutableList A01;

    public GroupPresenceInfo(Parcel parcel) {
        this.A00 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
        this.A01 = ImmutableList.copyOf((Collection) parcel.createTypedArrayList(User.CREATOR));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.A01);
        parcel.writeParcelable(this.A00, i);
    }

    public GroupPresenceInfo(ThreadSummary threadSummary, ImmutableList immutableList) {
        this.A00 = threadSummary;
        this.A01 = immutableList;
    }
}
