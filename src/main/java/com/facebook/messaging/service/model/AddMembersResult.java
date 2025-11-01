package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AddMembersResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(80);
    public long A00;
    public ImmutableList A01;

    public AddMembersResult(ImmutableList immutableList, long j) {
        this.A00 = j;
        this.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeList(this.A01);
    }
}
