package com.facebook.messaging.memories.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes6.dex */
public final class MemoryPresendMessageModel extends C0JW implements Parcelable {
    public long A00;
    public String A01;
    public static final Parcelable.Creator CREATOR = new EDQ(15);
    public static final Parcelable.Creator A02 = new EDQ(14);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
    }
}
