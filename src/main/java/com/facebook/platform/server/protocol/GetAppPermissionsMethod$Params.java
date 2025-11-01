package com.facebook.platform.server.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class GetAppPermissionsMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(88);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
