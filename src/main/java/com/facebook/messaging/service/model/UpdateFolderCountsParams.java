package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EnumC28011By;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class UpdateFolderCountsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(24);
    public int A00;
    public int A01;
    public EnumC28011By A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
