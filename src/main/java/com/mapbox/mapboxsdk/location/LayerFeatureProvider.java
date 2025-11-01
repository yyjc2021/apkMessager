package com.mapbox.mapboxsdk.location;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import p000X.AbstractC22355AkG;

/* loaded from: classes10.dex */
public class LayerFeatureProvider {
    public Feature generateLocationFeature(Feature feature, LocationComponentOptions locationComponentOptions) {
        if (feature != null) {
            return feature;
        }
        Feature featureFromGeometry = Feature.fromGeometry(Point.fromLngLat(0.0d, 0.0d));
        Float fA0o = AbstractC22355AkG.A0o();
        featureFromGeometry.addNumberProperty(LocationComponentConstants.PROPERTY_GPS_BEARING, fA0o);
        featureFromGeometry.addNumberProperty(LocationComponentConstants.PROPERTY_COMPASS_BEARING, fA0o);
        featureFromGeometry.addBooleanProperty(LocationComponentConstants.PROPERTY_LOCATION_STALE, Boolean.valueOf(locationComponentOptions.enableStaleState));
        return featureFromGeometry;
    }
}
