package com.facebook.messaging.sharedalbum.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes6.dex */
public final class Photos extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(35);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A00);
    }
}
