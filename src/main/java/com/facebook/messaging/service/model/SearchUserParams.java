package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class SearchUserParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(18);
    public int A00;
    public ImmutableSet A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A01.asList());
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
    }
}
