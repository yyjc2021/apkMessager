package com.mapbox.mapboxsdk.maps;

import android.graphics.PointF;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.geometry.ProjectedMeters;
import com.mapbox.mapboxsdk.geometry.VisibleRegion;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50866Og1;
import p000X.ECG;

/* loaded from: classes10.dex */
public class Projection {
    public int[] contentPadding = {0, 0, 0, 0};
    public final MapView mapView;
    public final NativeMap nativeMapView;

    public Projection(NativeMap nativeMap, MapView mapView) {
        this.nativeMapView = nativeMap;
        this.mapView = mapView;
    }

    public static double bearing(LatLng latLng, LatLng latLng2) {
        double dDegreesToRadians = degreesToRadians(latLng.longitude);
        double dDegreesToRadians2 = degreesToRadians(latLng2.longitude);
        double dDegreesToRadians3 = degreesToRadians(latLng.latitude);
        double dDegreesToRadians4 = degreesToRadians(latLng2.latitude);
        double d = dDegreesToRadians2 - dDegreesToRadians;
        double dSin = Math.sin(d);
        double dCos = Math.cos(dDegreesToRadians4);
        return radiansToDegrees(Math.atan2(dSin * dCos, (Math.cos(dDegreesToRadians3) * Math.sin(dDegreesToRadians4)) - ((Math.sin(dDegreesToRadians3) * dCos) * Math.cos(d))));
    }

    public static double degreesToRadians(double d) {
        return AbstractC50866Og1.A01(d % 360.0d);
    }

    public static double getLongitudeSpan(double d, double d2) {
        double dA00 = AbstractC50863Ofy.A00(d, d2);
        return d > d2 ? dA00 : 360.0d - dA00;
    }

    public static double radiansToDegrees(double d) {
        return ((d % 6.283185307179586d) * 180.0d) / 3.141592653589793d;
    }

    public double calculateZoom(float f) {
        return this.nativeMapView.getZoom() + (Math.log(f) / Math.log(2.0d));
    }

    public LatLng fromScreenLocation(PointF pointF) {
        return this.nativeMapView.latLngForPixel(pointF);
    }

    public int[] getContentPadding() {
        return this.contentPadding;
    }

    public float getHeight() {
        return this.mapView.getHeight();
    }

    public LatLng getLatLngForProjectedMeters(ProjectedMeters projectedMeters) {
        return this.nativeMapView.latLngForProjectedMeters(projectedMeters);
    }

    public double getMetersPerPixelAtLatitude(double d) {
        return this.nativeMapView.getMetersPerPixelAtLatitude(d);
    }

    public ProjectedMeters getProjectedMetersForLatLng(LatLng latLng) {
        return this.nativeMapView.projectedMetersForLatLng(latLng);
    }

    public VisibleRegion getVisibleRegion(boolean z) {
        float fA0G;
        float width;
        float f;
        float height;
        if (z) {
            width = this.mapView.getWidth();
            height = this.mapView.getHeight();
            fA0G = 0.0f;
            f = 0.0f;
        } else {
            fA0G = AbstractC50863Ofy.A0G(this.contentPadding);
            int width2 = this.mapView.getWidth();
            int[] iArr = this.contentPadding;
            width = width2 - iArr[2];
            f = iArr[1];
            height = this.mapView.getHeight() - this.contentPadding[3];
        }
        LatLng latLngA0c = AbstractC50866Og1.A0c(this, ((width - fA0G) / 2.0f) + fA0G, ((height - f) / 2.0f) + f);
        LatLng latLngA0c2 = AbstractC50866Og1.A0c(this, fA0G, f);
        LatLng latLngA0c3 = AbstractC50866Og1.A0c(this, width, f);
        LatLng latLngA0c4 = AbstractC50866Og1.A0c(this, width, height);
        LatLng latLngA0c5 = AbstractC50866Og1.A0c(this, fA0G, height);
        ArrayList arrayListA15 = ECG.A15(latLngA0c3);
        arrayListA15.add(latLngA0c4);
        arrayListA15.add(latLngA0c5);
        arrayListA15.add(latLngA0c2);
        Iterator it = arrayListA15.iterator();
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = -90.0d;
        double d4 = 90.0d;
        double d5 = 0.0d;
        double d6 = 0.0d;
        while (it.hasNext()) {
            LatLng latLng = (LatLng) it.next();
            if (bearing(latLngA0c, latLng) >= 0.0d) {
                double d7 = latLng.longitude;
                double longitudeSpan = getLongitudeSpan(d7, latLngA0c.longitude);
                if (longitudeSpan > d6) {
                    d = d7;
                    d6 = longitudeSpan;
                }
            } else {
                double d8 = latLngA0c.longitude;
                double d9 = latLng.longitude;
                double longitudeSpan2 = getLongitudeSpan(d8, d9);
                if (longitudeSpan2 > d5) {
                    d2 = d9;
                    d5 = longitudeSpan2;
                }
            }
            double d10 = latLng.latitude;
            if (d3 < d10) {
                d3 = d10;
            }
            if (d4 > d10) {
                d4 = d10;
            }
        }
        if (d < d2) {
            d += 360.0d;
        }
        return new VisibleRegion(latLngA0c2, latLngA0c3, latLngA0c5, latLngA0c4, LatLngBounds.from(d3, d, d4, d2));
    }

    public float getWidth() {
        return this.mapView.getWidth();
    }

    public void invalidateContentPadding() {
        setContentPadding(this.contentPadding);
    }

    public void setContentPadding(int[] iArr) {
        this.contentPadding = iArr;
        int length = iArr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = iArr[i];
        }
        this.nativeMapView.setContentPadding(fArr);
    }

    public PointF toScreenLocation(LatLng latLng) {
        return this.nativeMapView.pixelForLatLng(latLng);
    }

    public VisibleRegion getVisibleRegion() {
        return getVisibleRegion(true);
    }
}
