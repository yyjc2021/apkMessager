package com.facebook.contacts.interfaces.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93734aB;

/* loaded from: classes9.dex */
public enum ContactsUploadVisibility implements Parcelable {
    SHOW,
    HIDE;

    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(36);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this);
    }
}
