package com.facebook.messaging.sync.delta;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PrefetchedSyncData implements Parcelable {
    public static final PrefetchedSyncData A03;
    public static final Parcelable.Creator CREATOR;
    public ImmutableList A00;
    public ImmutableMap A01;
    public ImmutableSet A02;

    static {
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        PrefetchedSyncData prefetchedSyncData = new PrefetchedSyncData();
        prefetchedSyncData.A01 = immutableMap;
        prefetchedSyncData.A00 = immutableListM410of;
        prefetchedSyncData.A02 = regularImmutableSet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = prefetchedSyncData;
        CREATOR = GUZ.A01(74);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(PrefetchedSyncData.class);
        stringHelper.add("threadSummariesByThreadKey", this.A01);
        stringHelper.add("threadsFetchedFromServer", this.A00);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.A01);
        parcel.writeList(this.A00);
        parcel.writeList(this.A02.asList());
    }
}
