package com.facebook.platform.opengraph.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class UploadStagingResourcePhotosOperation$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(86);
    public ImmutableMap A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A00);
    }
}
