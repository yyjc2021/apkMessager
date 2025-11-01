package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.Name;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class EditDisplayNameParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(87);
    public Name A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
    }
}
