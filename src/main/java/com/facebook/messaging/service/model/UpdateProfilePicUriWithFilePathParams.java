package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class UpdateProfilePicUriWithFilePathParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(26);
    public UserKey A00;
    public ProfilePicUriWithFilePath A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00.A04());
        parcel.writeParcelable(this.A01, i);
    }
}
