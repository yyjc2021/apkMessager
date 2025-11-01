package com.mapbox.mapboxsdk.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.AnonymousClass001;
import p000X.AnonymousClass085;
import p000X.C18O;

/* loaded from: classes10.dex */
public class VisibleRegion implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.mapbox.mapboxsdk.geometry.VisibleRegion.1
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            VisibleRegion visibleRegion = new VisibleRegion(parcel);
            synchronized (AnonymousClass085.A00) {
            }
            return visibleRegion;
        }

        @Override // android.os.Parcelable.Creator
        public VisibleRegion[] newArray(int i) {
            return new VisibleRegion[i];
        }

        @Override // android.os.Parcelable.Creator
        public VisibleRegion createFromParcel(Parcel parcel) {
            return new VisibleRegion(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new VisibleRegion[i];
        }
    };
    public final LatLng farLeft;
    public final LatLng farRight;
    public final LatLngBounds latLngBounds;
    public final LatLng nearLeft;
    public final LatLng nearRight;

    public VisibleRegion(Parcel parcel) {
        this.farLeft = (LatLng) C18O.A07(parcel, LatLng.class);
        this.farRight = (LatLng) C18O.A07(parcel, LatLng.class);
        this.nearLeft = (LatLng) C18O.A07(parcel, LatLng.class);
        this.nearRight = (LatLng) C18O.A07(parcel, LatLng.class);
        this.latLngBounds = (LatLngBounds) C18O.A07(parcel, LatLngBounds.class);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof VisibleRegion) {
            if (obj != this) {
                VisibleRegion visibleRegion = (VisibleRegion) obj;
                if (!this.farLeft.equals(visibleRegion.farLeft) || !this.farRight.equals(visibleRegion.farRight) || !this.nearLeft.equals(visibleRegion.nearLeft) || !this.nearRight.equals(visibleRegion.nearRight) || !this.latLngBounds.equals(visibleRegion.latLngBounds)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.farLeft.hashCode() + 90 + ((this.farRight.hashCode() + 90) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + ((this.nearLeft.hashCode() + 180) * 1000000) + ((this.nearRight.hashCode() + 180) * 1000000000);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[farLeft [");
        sbA0k.append(this.farLeft);
        sbA0k.append("], farRight [");
        sbA0k.append(this.farRight);
        sbA0k.append("], nearLeft [");
        sbA0k.append(this.nearLeft);
        sbA0k.append("], nearRight [");
        sbA0k.append(this.nearRight);
        sbA0k.append("], latLngBounds [");
        sbA0k.append(this.latLngBounds);
        return AnonymousClass001.A0e("]]", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.farLeft, i);
        parcel.writeParcelable(this.farRight, i);
        parcel.writeParcelable(this.nearLeft, i);
        parcel.writeParcelable(this.nearRight, i);
        parcel.writeParcelable(this.latLngBounds, i);
    }

    /* renamed from: com.mapbox.mapboxsdk.geometry.VisibleRegion$1 */
    public class C04311 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            VisibleRegion visibleRegion = new VisibleRegion(parcel);
            synchronized (AnonymousClass085.A00) {
            }
            return visibleRegion;
        }

        @Override // android.os.Parcelable.Creator
        public VisibleRegion[] newArray(int i) {
            return new VisibleRegion[i];
        }

        @Override // android.os.Parcelable.Creator
        public VisibleRegion createFromParcel(Parcel parcel) {
            return new VisibleRegion(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new VisibleRegion[i];
        }
    }

    public /* synthetic */ VisibleRegion(Parcel parcel, C04311 c04311) {
        this(parcel);
    }

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.farLeft = latLng;
        this.farRight = latLng2;
        this.nearLeft = latLng3;
        this.nearRight = latLng4;
        this.latLngBounds = latLngBounds;
    }
}
