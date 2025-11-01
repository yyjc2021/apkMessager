package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44810L6p;

/* loaded from: classes10.dex */
public final class FetchDeltaContactsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(58);
    public int A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
    }
}
