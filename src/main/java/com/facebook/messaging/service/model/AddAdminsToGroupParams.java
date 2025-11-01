package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class AddAdminsToGroupParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(78);
    public ThreadKey A00;
    public ImmutableList A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
