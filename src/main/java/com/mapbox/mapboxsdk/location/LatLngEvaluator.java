package com.mapbox.mapboxsdk.location;

import android.animation.TypeEvaluator;
import com.mapbox.mapboxsdk.geometry.LatLng;

/* loaded from: classes10.dex */
public class LatLngEvaluator implements TypeEvaluator {
    public final LatLng latLng = new LatLng();

    @Override // android.animation.TypeEvaluator
    public LatLng evaluate(float f, LatLng latLng, LatLng latLng2) {
        LatLng latLng3 = this.latLng;
        double d = latLng.latitude;
        double d2 = f;
        latLng3.setLatitude(d + ((latLng2.latitude - d) * d2));
        double d3 = latLng.longitude;
        latLng3.setLongitude(d3 + ((latLng2.longitude - d3) * d2));
        return latLng3;
    }
}
