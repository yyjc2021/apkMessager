package com.facebook.video.events;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C186168pY;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class VideoCacheStatus implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(0);
    public final String A00;
    public final boolean A01;

    public VideoCacheStatus(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
