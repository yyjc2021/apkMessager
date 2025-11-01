package com.mapbox.mapboxsdk.camera;

import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.mapboxsdk.camera.CameraUpdateFactory;
import com.mapbox.mapboxsdk.geometry.LatLng;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.AnonymousClass085;
import p000X.C18O;

/* loaded from: classes10.dex */
public final class CameraPosition implements Parcelable {
    public final double bearing;
    public final LatLng target;
    public final double tilt;
    public final double zoom;
    public static final CameraPosition DEFAULT = new CameraPosition(new LatLng(), 0.0d, 0.0d, 0.0d);
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.mapbox.mapboxsdk.camera.CameraPosition.1
        @Override // android.os.Parcelable.Creator
        public CameraPosition createFromParcel(Parcel parcel) {
            double d = parcel.readDouble();
            return new CameraPosition((LatLng) C18O.A07(parcel, LatLng.class), parcel.readDouble(), parcel.readDouble(), d);
        }

        @Override // android.os.Parcelable.Creator
        public CameraPosition[] newArray(int i) {
            return new CameraPosition[i];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            CameraPosition cameraPositionCreateFromParcel = createFromParcel(parcel);
            synchronized (AnonymousClass085.A00) {
            }
            return cameraPositionCreateFromParcel;
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int i) {
            return new CameraPosition[i];
        }
    };

    public CameraPosition(LatLng latLng, double d, double d2, double d3) {
        this.target = latLng;
        this.bearing = d3;
        this.tilt = d2;
        this.zoom = d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                CameraPosition cameraPosition = (CameraPosition) obj;
                LatLng latLng = this.target;
                if ((latLng != null && !latLng.equals(cameraPosition.target)) || this.zoom != cameraPosition.zoom || this.tilt != cameraPosition.tilt || this.bearing != cameraPosition.bearing) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A03(this.target) + 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Target: ");
        sbA0k.append(this.target);
        sbA0k.append(", Zoom:");
        sbA0k.append(this.zoom);
        sbA0k.append(", Bearing:");
        sbA0k.append(this.bearing);
        sbA0k.append(", Tilt:");
        sbA0k.append(this.tilt);
        return sbA0k.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.bearing);
        parcel.writeParcelable(this.target, i);
        parcel.writeDouble(this.tilt);
        parcel.writeDouble(this.zoom);
    }

    public final class Builder {
        public double bearing;
        public LatLng target;
        public double tilt;
        public double zoom;

        public Builder(TypedArray typedArray) {
            AbstractC50866Og1.A1L(this);
            if (typedArray != null) {
                this.bearing = typedArray.getFloat(2, 0.0f);
                this.target = new LatLng(typedArray.getFloat(3, 0.0f), typedArray.getFloat(4, 0.0f));
                this.tilt = typedArray.getFloat(5, 0.0f);
                this.zoom = typedArray.getFloat(6, 0.0f);
            }
        }

        public Builder bearing(double d) {
            while (d >= 360.0d) {
                d -= 360.0d;
            }
            while (d < 0.0d) {
                d += 360.0d;
            }
            this.bearing = d;
            return this;
        }

        public CameraPosition build() {
            return new CameraPosition(this.target, this.zoom, this.tilt, this.bearing);
        }

        public Builder target(LatLng latLng) {
            this.target = latLng;
            return this;
        }

        public Builder tilt(double d) {
            this.tilt = Math.max(0.0d, Math.min(60.0d, d));
            return this;
        }

        public Builder zoom(double d) {
            this.zoom = d;
            return this;
        }

        public Builder(CameraUpdateFactory.CameraPositionUpdate cameraPositionUpdate) {
            AbstractC50866Og1.A1L(this);
            if (cameraPositionUpdate != null) {
                this.bearing = cameraPositionUpdate.bearing;
                this.target = cameraPositionUpdate.target;
                this.tilt = cameraPositionUpdate.tilt;
                this.zoom = cameraPositionUpdate.zoom;
            }
        }

        public Builder(CameraPosition cameraPosition) {
            AbstractC50866Og1.A1L(this);
            if (cameraPosition != null) {
                this.bearing = cameraPosition.bearing;
                this.target = cameraPosition.target;
                this.tilt = cameraPosition.tilt;
                this.zoom = cameraPosition.zoom;
            }
        }

        public Builder(CameraUpdateFactory.ZoomUpdate zoomUpdate) {
            AbstractC50866Og1.A1L(this);
            if (zoomUpdate != null) {
                this.zoom = zoomUpdate.zoom;
            }
        }

        public Builder() {
            AbstractC50866Og1.A1L(this);
        }
    }
}
