package com.mapbox.mapboxsdk.location;

import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.MapboxAnimator;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class MapboxAnimatorProvider {
    public static MapboxAnimatorProvider INSTANCE;

    public static MapboxAnimatorProvider getInstance() {
        MapboxAnimatorProvider mapboxAnimatorProvider = INSTANCE;
        if (mapboxAnimatorProvider != null) {
            return mapboxAnimatorProvider;
        }
        MapboxAnimatorProvider mapboxAnimatorProvider2 = new MapboxAnimatorProvider();
        INSTANCE = mapboxAnimatorProvider2;
        return mapboxAnimatorProvider2;
    }

    public MapboxCameraAnimatorAdapter cameraAnimator(Float f, Float f2, MapboxAnimator.AnimationsValueChangeListener animationsValueChangeListener, MapboxMap.CancelableCallback cancelableCallback) {
        return new MapboxCameraAnimatorAdapter(f, f2, animationsValueChangeListener, cancelableCallback);
    }

    public MapboxFloatAnimator floatAnimator(Float f, Float f2, MapboxAnimator.AnimationsValueChangeListener animationsValueChangeListener, int i) {
        return new MapboxFloatAnimator((Object) f, (Object) f2, animationsValueChangeListener, i);
    }

    public MapboxLatLngAnimator latLngAnimator(LatLng latLng, LatLng latLng2, MapboxAnimator.AnimationsValueChangeListener animationsValueChangeListener, int i) {
        return new MapboxLatLngAnimator((Object) latLng, (Object) latLng2, animationsValueChangeListener, i);
    }
}
