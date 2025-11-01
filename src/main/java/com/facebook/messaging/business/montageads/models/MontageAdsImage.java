package com.facebook.messaging.business.montageads.models;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class MontageAdsImage implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(89);
    public int A00;
    public int A01;
    public Uri A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageAdsImage) {
                MontageAdsImage montageAdsImage = (MontageAdsImage) obj;
                if (this.A00 != montageAdsImage.A00 || !C24750yX.areEqual(this.A02, montageAdsImage.A02) || this.A01 != montageAdsImage.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, this.A00 + 31) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        Uri uri = this.A02;
        if (uri == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri, i);
        }
        parcel.writeInt(this.A01);
    }
}
