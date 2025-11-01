package com.facebook.android.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165637oT;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class LatLngBounds implements Parcelable {
    public static final LatLngBounds A02 = new LatLngBounds(new LatLng(-90.0d, -180.0d), new LatLng(90.0d, 180.0d));
    public static final Parcelable.Creator CREATOR = new C48760NRu(96);
    public LatLng A00;
    public LatLng A01;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        double d = latLng.A00;
        double d2 = latLng2.A00;
        if (d <= d2) {
            this.A01 = latLng;
            this.A00 = latLng2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Southern latitude (");
            sbA0k.append(d);
            sbA0k.append(") exceeds Northern latitude (");
            sbA0k.append(d2);
            throw AnonymousClass001.A0M(").", sbA0k);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LatLngBounds) {
                LatLngBounds latLngBounds = (LatLngBounds) obj;
                if (!this.A00.equals(latLngBounds.A00) || !this.A01.equals(latLngBounds.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A00, 527));
    }

    public String toString() {
        StringBuilder sbA0p = AbstractC50866Og1.A0p(this);
        sbA0p.append("{northeast=");
        sbA0p.append(this.A00);
        sbA0p.append(", southwest=");
        return AbstractC165637oT.A0v(this.A01, sbA0p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
