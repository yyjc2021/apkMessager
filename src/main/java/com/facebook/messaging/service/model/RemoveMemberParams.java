package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class RemoveMemberParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(16);
    public ThreadKey A00;
    public UserKey A01;
    public ImmutableList A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeList(this.A02);
        parcel.writeParcelable(this.A01, i);
    }
}
