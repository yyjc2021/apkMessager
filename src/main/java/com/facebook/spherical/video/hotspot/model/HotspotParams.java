package com.facebook.spherical.video.hotspot.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class HotspotParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(1);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HotspotParams) {
                HotspotParams hotspotParams = (HotspotParams) obj;
                if (!C24750yX.areEqual(this.A00, hotspotParams.A00) || !C24750yX.areEqual(this.A01, hotspotParams.A01) || !C24750yX.areEqual(this.A02, hotspotParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
