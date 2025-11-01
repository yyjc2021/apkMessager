package com.facebook.platform.server.protocol;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes7.dex */
public final class UploadStagingResourcePhotoMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(93);
    public Bitmap A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
