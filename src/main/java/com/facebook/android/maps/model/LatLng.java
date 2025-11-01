package com.facebook.android.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50866Og1;
import p000X.C18O;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class LatLng implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48760NRu(95);
    public double A00;
    public double A01;

    public LatLng(double d, double d2) {
        this.A00 = d;
        this.A01 = d2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LatLng) {
                LatLng latLng = (LatLng) obj;
                if (AbstractC50863Ofy.A00(this.A00, latLng.A00) >= 0.002d || AbstractC50863Ofy.A00(this.A01, latLng.A01) >= 2.0E-4d) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (int) ((((17.0d * 31.0d) + this.A00) * 31.0d) + this.A01);
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("{latitude=");
        sbA0p.append(this.A00);
        sbA0p.append(", longitude=");
        sbA0p.append(this.A01);
        return C18O.A0n(sbA0p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
    }
}
