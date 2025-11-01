package com.facebook.messaging.profilepicture.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.user.profilepic.PicSquare;
import p000X.EGL;

/* loaded from: classes5.dex */
public final class GetLoggedInUserProfilePicGraphQlResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(26);
    public TriState A00;
    public PicSquare A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A00.getDbValue());
    }
}
