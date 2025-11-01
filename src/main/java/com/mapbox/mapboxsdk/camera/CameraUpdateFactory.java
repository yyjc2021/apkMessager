package com.mapbox.mapboxsdk.camera;

import android.graphics.Point;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Projection;
import com.mapbox.mapboxsdk.maps.UiSettings;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22364AkP;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;

/* loaded from: classes10.dex */
public final class CameraUpdateFactory {

    public final class CameraMoveUpdate implements CameraUpdate {

        /* renamed from: x */
        public float f3846x;

        /* renamed from: y */
        public float f3847y;

        public CameraMoveUpdate(float f, float f2) {
            this.f3846x = f;
            this.f3847y = f2;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && getClass() == obj.getClass()) {
                    CameraMoveUpdate cameraMoveUpdate = (CameraMoveUpdate) obj;
                    if (Float.compare(cameraMoveUpdate.f3846x, this.f3846x) != 0 || Float.compare(cameraMoveUpdate.f3847y, this.f3847y) != 0) {
                    }
                }
                return false;
            }
            return true;
        }

        @Override // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition getCameraPosition(MapboxMap mapboxMap) {
            UiSettings uiSettings = mapboxMap.uiSettings;
            Projection projection = mapboxMap.projection;
            float width = uiSettings.getWidth();
            float height = uiSettings.getHeight();
            float f = mapboxMap.projection.contentPadding[1];
            LatLng latLngA0c = AbstractC50866Og1.A0c(projection, (((width - AbstractC50863Ofy.A0G(r6)) + f) / 2.0f) + this.f3846x, (((height + f) - r6[3]) / 2.0f) + this.f3847y);
            CameraPosition cameraPositionA0Y = AbstractC50865Og0.A0Y(mapboxMap);
            CameraPosition.Builder builder = new CameraPosition.Builder();
            builder.target = latLngA0c;
            builder.zoom = cameraPositionA0Y.zoom;
            builder.tilt(cameraPositionA0Y.tilt);
            builder.bearing(cameraPositionA0Y.bearing);
            return builder.build();
        }

        public int hashCode() {
            float f = this.f3846x;
            int iA06 = AbstractC50866Og1.A06((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)), f) * 31;
            float f2 = this.f3847y;
            return iA06 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
        }

        public String toString() {
            return AbstractC10760Rg.A0d("CameraMoveUpdate{x=", ", y=", '}', this.f3846x, this.f3847y);
        }
    }

    public final class CameraPositionUpdate implements CameraUpdate {
        public final double bearing;
        public final LatLng target;
        public final double tilt;
        public final double zoom;

        public CameraPositionUpdate(double d, LatLng latLng, double d2, double d3) {
            this.bearing = d;
            this.target = latLng;
            this.tilt = d2;
            this.zoom = d3;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                CameraPositionUpdate cameraPositionUpdate = (CameraPositionUpdate) obj;
                if (Double.compare(cameraPositionUpdate.bearing, this.bearing) != 0 || Double.compare(cameraPositionUpdate.tilt, this.tilt) != 0 || Double.compare(cameraPositionUpdate.zoom, this.zoom) != 0) {
                    return false;
                }
                LatLng latLng = this.target;
                LatLng latLng2 = cameraPositionUpdate.target;
                if (latLng != null) {
                    return latLng.equals(latLng2);
                }
                if (latLng2 != null) {
                    return false;
                }
            }
            return true;
        }

        public double getBearing() {
            return this.bearing;
        }

        @Override // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition getCameraPosition(MapboxMap mapboxMap) {
            CameraPosition.Builder builder;
            CameraPosition cameraPositionA0Y = AbstractC50865Og0.A0Y(mapboxMap);
            if (this.target == null) {
                builder = new CameraPosition.Builder(this);
                builder.target = cameraPositionA0Y.target;
            } else {
                builder = new CameraPosition.Builder(this);
            }
            return builder.build();
        }

        public LatLng getTarget() {
            return this.target;
        }

        public double getTilt() {
            return this.tilt;
        }

        public double getZoom() {
            return this.zoom;
        }

        public int hashCode() {
            long jDoubleToLongBits = Double.doubleToLongBits(this.bearing);
            return AnonymousClass002.A02(Double.doubleToLongBits(this.zoom), AnonymousClass002.A02(Double.doubleToLongBits(this.tilt), ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + AnonymousClass001.A03(this.target)) * 31) * 31);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CameraPositionUpdate{bearing=");
            sbA0k.append(this.bearing);
            sbA0k.append(", target=");
            sbA0k.append(this.target);
            sbA0k.append(", tilt=");
            sbA0k.append(this.tilt);
            sbA0k.append(", zoom=");
            sbA0k.append(this.zoom);
            return AnonymousClass001.A0f(sbA0k);
        }
    }

    public static CameraUpdate bearingTo(double d) {
        return new CameraPositionUpdate(d, null, -1.0d, -1.0d);
    }

    public static CameraUpdate newCameraPosition(CameraPosition cameraPosition) {
        return new CameraPositionUpdate(cameraPosition.bearing, cameraPosition.target, cameraPosition.tilt, cameraPosition.zoom);
    }

    public static CameraUpdate newLatLng(LatLng latLng) {
        return new CameraPositionUpdate(-1.0d, latLng, -1.0d, -1.0d);
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i) {
        return newLatLngBounds(latLngBounds, i, i, i, i);
    }

    public static CameraUpdate newLatLngZoom(LatLng latLng, double d) {
        return new CameraPositionUpdate(-1.0d, latLng, -1.0d, d);
    }

    public static CameraUpdate tiltTo(double d) {
        return new CameraPositionUpdate(-1.0d, null, d, -1.0d);
    }

    public static CameraUpdate zoomBy(double d) {
        return new ZoomUpdate(2, d);
    }

    public static CameraUpdate zoomIn() {
        return new ZoomUpdate(0);
    }

    public static CameraUpdate zoomOut() {
        return new ZoomUpdate(1);
    }

    public static CameraUpdate zoomTo(double d) {
        return new ZoomUpdate(3, d);
    }

    public final class CameraBoundsUpdate implements CameraUpdate {
        public LatLngBounds bounds;
        public int[] padding;

        public CameraBoundsUpdate(LatLngBounds latLngBounds, int[] iArr) {
            this.bounds = latLngBounds;
            this.padding = iArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            CameraBoundsUpdate cameraBoundsUpdate = (CameraBoundsUpdate) obj;
            if (this.bounds.equals(cameraBoundsUpdate.bounds)) {
                return Arrays.equals(this.padding, cameraBoundsUpdate.padding);
            }
            return false;
        }

        public LatLngBounds getBounds() {
            return this.bounds;
        }

        @Override // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition getCameraPosition(MapboxMap mapboxMap) {
            return mapboxMap.getCameraForLatLngBounds(this.bounds, this.padding);
        }

        public int[] getPadding() {
            return this.padding;
        }

        public int hashCode() {
            return C18N.A06(this.bounds) + Arrays.hashCode(this.padding);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CameraBoundsUpdate{bounds=");
            sbA0k.append(this.bounds);
            sbA0k.append(", padding=");
            sbA0k.append(Arrays.toString(this.padding));
            return AnonymousClass001.A0f(sbA0k);
        }

        public CameraBoundsUpdate(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
            this(latLngBounds, new int[]{i, i2, i3, i4});
        }
    }

    public final class ZoomUpdate implements CameraUpdate {
        public static final int ZOOM_BY = 2;
        public static final int ZOOM_IN = 0;
        public static final int ZOOM_OUT = 1;
        public static final int ZOOM_TO = 3;
        public static final int ZOOM_TO_POINT = 4;
        public final int type;

        /* renamed from: x */
        public float f3848x;

        /* renamed from: y */
        public float f3849y;
        public final double zoom;

        public ZoomUpdate(int i) {
            this.type = i;
            this.zoom = 0.0d;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && getClass() == obj.getClass()) {
                    ZoomUpdate zoomUpdate = (ZoomUpdate) obj;
                    if (this.type != zoomUpdate.type || Double.compare(zoomUpdate.zoom, this.zoom) != 0 || Float.compare(zoomUpdate.f3848x, this.f3848x) != 0 || Float.compare(zoomUpdate.f3849y, this.f3849y) != 0) {
                    }
                }
                return false;
            }
            return true;
        }

        @Override // com.mapbox.mapboxsdk.camera.CameraUpdate
        public CameraPosition getCameraPosition(MapboxMap mapboxMap) {
            CameraPosition.Builder builder;
            CameraPosition cameraPositionA0Y = AbstractC50865Og0.A0Y(mapboxMap);
            if (this.type != 4) {
                builder = new CameraPosition.Builder(cameraPositionA0Y);
                builder.zoom = transformZoom(cameraPositionA0Y.zoom);
            } else {
                builder = new CameraPosition.Builder(cameraPositionA0Y);
                builder.zoom = transformZoom(cameraPositionA0Y.zoom);
                builder.target = AbstractC50866Og1.A0c(mapboxMap.projection, this.f3848x, this.f3849y);
            }
            return builder.build();
        }

        public int getType() {
            return this.type;
        }

        public float getX() {
            return this.f3848x;
        }

        public float getY() {
            return this.f3849y;
        }

        public double getZoom() {
            return this.zoom;
        }

        public int hashCode() {
            int iA00 = AbstractC22364AkP.A00(Double.doubleToLongBits(this.zoom), this.type * 31);
            float f = this.f3848x;
            int iA06 = (iA00 + AbstractC50866Og1.A06((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)), f)) * 31;
            float f2 = this.f3849y;
            return iA06 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("ZoomUpdate{type=");
            sbA0k.append(this.type);
            sbA0k.append(", zoom=");
            sbA0k.append(this.zoom);
            sbA0k.append(", x=");
            sbA0k.append(this.f3848x);
            sbA0k.append(", y=");
            sbA0k.append(this.f3849y);
            return AnonymousClass001.A0f(sbA0k);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0010, code lost:
        
            if (r1 != 4) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public double transformZoom(double d) {
            int i = this.type;
            if (i == 0) {
                return d + 1.0d;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return this.zoom;
                    }
                }
                return d + this.zoom;
            }
            d -= 1.0d;
            if (d < 0.0d) {
                return 0.0d;
            }
            return d;
        }

        public ZoomUpdate(double d, float f, float f2) {
            this.type = 4;
            this.zoom = d;
            this.f3848x = f;
            this.f3849y = f2;
        }

        public ZoomUpdate(int i, double d) {
            this.type = i;
            this.zoom = d;
        }
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        return new CameraBoundsUpdate(latLngBounds, i, i2, i3, i4);
    }

    public static CameraUpdate zoomBy(double d, Point point) {
        return new ZoomUpdate(d, point.x, point.y);
    }
}
