package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44810L6p;
import p000X.C18N;
import p000X.MHP;

/* loaded from: classes9.dex */
public final class UploadFriendFinderContactsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(65);
    public MHP A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18N.A1D(parcel, this.A00);
    }
}
