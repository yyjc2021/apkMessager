package com.facebook.android.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50866Og1;
import p000X.C18O;
import p000X.C48760NRu;

/* loaded from: classes10.dex */
public final class CameraPosition implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48760NRu(94);
    public float A00;
    public float A01;
    public float A02;
    public LatLng A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CameraPosition) {
                CameraPosition cameraPosition = (CameraPosition) obj;
                if (this.A00 == cameraPosition.A00) {
                    LatLng latLng = this.A03;
                    LatLng latLng2 = cameraPosition.A03;
                    if (latLng == null) {
                        if (latLng2 == null) {
                        }
                    } else if (latLng.equals(latLng2) && this.A01 == cameraPosition.A01 && this.A02 == cameraPosition.A02) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (int) (((((((this.A03 != null ? (17.0f * 31.0f) + r0.hashCode() : 17.0f) * 31.0f) + this.A02) * 31.0f) + this.A01) * 31.0f) + this.A00);
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("{target=");
        sbA0p.append(this.A03);
        sbA0p.append(", zoom=");
        sbA0p.append(this.A02);
        sbA0p.append(", tilt=");
        sbA0p.append(this.A01);
        sbA0p.append(", bearing=");
        sbA0p.append(this.A00);
        return C18O.A0n(sbA0p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A03, i);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A00);
    }
}
