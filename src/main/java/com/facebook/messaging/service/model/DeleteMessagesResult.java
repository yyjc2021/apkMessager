package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import java.util.Map;
import java.util.Set;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class DeleteMessagesResult implements Parcelable {
    public static final DeleteMessagesResult A07;
    public static final Parcelable.Creator CREATOR;
    public ThreadKey A00;
    public ThreadSummary A01;
    public ImmutableMap A02;
    public ImmutableSet A03;
    public ImmutableSet A04;
    public boolean A05;
    public boolean A06;

    static {
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        A07 = new DeleteMessagesResult(null, null, RegularImmutableMap.A03, regularImmutableSet, regularImmutableSet, false, false);
        CREATOR = EGL.A00(83);
    }

    public DeleteMessagesResult(ThreadKey threadKey, ThreadSummary threadSummary, Map map, Set set, Set set2, boolean z, boolean z2) {
        this.A01 = threadSummary;
        this.A00 = threadKey;
        this.A03 = ImmutableSet.A08(set);
        this.A02 = ImmutableMap.copyOf(map);
        this.A04 = ImmutableSet.A08(set2);
        this.A05 = z;
        this.A06 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeSerializable(this.A03);
        parcel.writeSerializable(this.A02);
        parcel.writeSerializable(this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
