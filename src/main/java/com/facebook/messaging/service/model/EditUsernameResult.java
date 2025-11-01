package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class EditUsernameResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(92);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
