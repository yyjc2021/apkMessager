package com.facebook.rtc.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes7.dex */
public final class RtcCallVideoOptions implements Parcelable {
    public static RtcCallVideoOptions A02 = new RtcCallVideoOptions(true, false);
    public static final Parcelable.Creator CREATOR = new C44839L7x(48);
    public final boolean A00;
    public final boolean A01;

    public RtcCallVideoOptions(boolean z, boolean z2) {
        this.A01 = z;
        this.A00 = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
