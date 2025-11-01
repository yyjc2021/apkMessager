package com.mapbox.mapboxsdk.location;

import android.content.Context;
import android.location.Location;
import android.view.MotionEvent;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.camera.CameraUpdate;
import com.mapbox.mapboxsdk.camera.CameraUpdateFactory;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.MapboxAnimator;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Transform;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C54021QmJ;
import p000X.PaI;
import p000X.PaL;
import p000X.PaO;

/* loaded from: classes10.dex */
public final class LocationCameraController {
    public boolean adjustFocalPoint;
    public int cameraMode;
    public final C54021QmJ initialGesturesManager;
    public final OnCameraTrackingChangedListener internalCameraTrackingChangedListener;
    public final C54021QmJ internalGesturesManager;
    public boolean isTransitioning;
    public final MapboxMap mapboxMap;
    public final PaL moveGestureDetector;
    public final OnCameraMoveInvalidateListener onCameraMoveInvalidateListener;
    public LocationComponentOptions options;
    public final Transform transform;
    public final MapboxAnimator.AnimationsValueChangeListener latLngValueListener = new MapboxAnimator.AnimationsValueChangeListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.2
        @Override // com.mapbox.mapboxsdk.location.MapboxAnimator.AnimationsValueChangeListener
        public void onNewAnimationValue(LatLng latLng) {
            LocationCameraController.this.setLatLng(latLng);
        }
    };
    public final MapboxAnimator.AnimationsValueChangeListener gpsBearingValueListener = new MapboxAnimator.AnimationsValueChangeListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.3
        @Override // com.mapbox.mapboxsdk.location.MapboxAnimator.AnimationsValueChangeListener
        public void onNewAnimationValue(Float f) {
            LocationCameraController locationCameraController = LocationCameraController.this;
            if (locationCameraController.cameraMode == 36 && AbstractC50865Og0.A0Y(locationCameraController.mapboxMap).bearing == 0.0d) {
                return;
            }
            LocationCameraController.this.setBearing(f.floatValue());
        }
    };
    public final MapboxAnimator.AnimationsValueChangeListener compassBearingValueListener = new MapboxAnimator.AnimationsValueChangeListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.4
        @Override // com.mapbox.mapboxsdk.location.MapboxAnimator.AnimationsValueChangeListener
        public void onNewAnimationValue(Float f) {
            LocationCameraController locationCameraController = LocationCameraController.this;
            int i = locationCameraController.cameraMode;
            if (i == 32 || i == 16) {
                locationCameraController.setBearing(f.floatValue());
            }
        }
    };
    public final MapboxAnimator.AnimationsValueChangeListener zoomValueListener = new MapboxAnimator.AnimationsValueChangeListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.5
        @Override // com.mapbox.mapboxsdk.location.MapboxAnimator.AnimationsValueChangeListener
        public void onNewAnimationValue(Float f) {
            LocationCameraController.this.setZoom(f.floatValue());
        }
    };
    public final MapboxAnimator.AnimationsValueChangeListener tiltValueListener = new MapboxAnimator.AnimationsValueChangeListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.6
        @Override // com.mapbox.mapboxsdk.location.MapboxAnimator.AnimationsValueChangeListener
        public void onNewAnimationValue(Float f) {
            LocationCameraController.this.setTilt(f.floatValue());
        }
    };
    public MapboxMap.OnMoveListener onMoveListener = new MapboxMap.OnMoveListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.7
        public boolean interrupt;

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMoveListener
        public void onMove(PaL paL) {
            if (!this.interrupt) {
                LocationCameraController locationCameraController = LocationCameraController.this;
                if (!locationCameraController.isLocationTracking() && !locationCameraController.isBearingTracking()) {
                    return;
                } else {
                    locationCameraController.setCameraMode(8);
                }
            }
            paL.A0A();
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMoveListener
        public void onMoveBegin(PaL paL) {
            if (LocationCameraController.this.options.trackingGesturesManagement && ((PaO) paL).A04.size() > 1) {
                float f = paL.A00;
                LocationCameraController locationCameraController = LocationCameraController.this;
                float f2 = locationCameraController.options.trackingMultiFingerMoveThreshold;
                if (f != f2 && locationCameraController.isLocationTracking()) {
                    paL.A00 = f2;
                    this.interrupt = true;
                    return;
                }
            }
            LocationCameraController.this.setCameraMode(8);
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMoveListener
        public void onMoveEnd(PaL paL) {
            LocationCameraController locationCameraController = LocationCameraController.this;
            LocationComponentOptions locationComponentOptions = locationCameraController.options;
            if (locationComponentOptions.trackingGesturesManagement && !this.interrupt && locationCameraController.isLocationTracking()) {
                paL.A00 = locationComponentOptions.trackingInitialMoveThreshold;
            }
            this.interrupt = false;
        }
    };
    public MapboxMap.OnRotateListener onRotateListener = new MapboxMap.OnRotateListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.8
        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnRotateListener
        public void onRotate(PaI paI) {
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnRotateListener
        public void onRotateBegin(PaI paI) {
            LocationCameraController locationCameraController = LocationCameraController.this;
            if (locationCameraController.isBearingTracking()) {
                locationCameraController.setCameraMode(8);
            }
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnRotateListener
        public void onRotateEnd(PaI paI) {
        }
    };
    public MapboxMap.OnFlingListener onFlingListener = new MapboxMap.OnFlingListener() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.9
        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnFlingListener
        public void onFling() {
            LocationCameraController.this.setCameraMode(8);
        }
    };

    public class LocationGesturesManager extends C54021QmJ {
        public LocationGesturesManager(Context context) {
            super(context, true);
        }

        @Override // p000X.C54021QmJ
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent != null && motionEvent.getActionMasked() == 1) {
                LocationCameraController.this.adjustGesturesThresholds();
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    public LocationCameraController(MapboxMap mapboxMap, Transform transform, PaL paL, OnCameraTrackingChangedListener onCameraTrackingChangedListener, OnCameraMoveInvalidateListener onCameraMoveInvalidateListener, C54021QmJ c54021QmJ, C54021QmJ c54021QmJ2) {
        this.mapboxMap = mapboxMap;
        this.transform = transform;
        this.moveGestureDetector = paL;
        this.internalCameraTrackingChangedListener = onCameraTrackingChangedListener;
        this.onCameraMoveInvalidateListener = onCameraMoveInvalidateListener;
        this.internalGesturesManager = c54021QmJ2;
        this.initialGesturesManager = c54021QmJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustGesturesThresholds() {
        PaL paL;
        float f;
        LocationComponentOptions locationComponentOptions = this.options;
        if (locationComponentOptions.trackingGesturesManagement) {
            if (isLocationTracking()) {
                this.adjustFocalPoint = true;
                paL = this.moveGestureDetector;
                f = locationComponentOptions.trackingInitialMoveThreshold;
            } else {
                paL = this.moveGestureDetector;
                f = 0.0f;
            }
            paL.A00 = f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBearingTracking() {
        int i = this.cameraMode;
        return i == 16 || i == 32 || i == 22 || i == 34 || i == 36;
    }

    private boolean isLocationBearingTracking() {
        int i = this.cameraMode;
        return i == 34 || i == 36 || i == 22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLocationTracking() {
        int i = this.cameraMode;
        return i == 24 || i == 32 || i == 34 || i == 36;
    }

    private void notifyCameraTrackingChangeListener(boolean z) {
        this.internalCameraTrackingChangedListener.onCameraTrackingChanged(this.cameraMode);
        if (!z || isLocationTracking()) {
            return;
        }
        this.mapboxMap.uiSettings.setFocalPoint(null);
        this.internalCameraTrackingChangedListener.onCameraTrackingDismissed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBearing(float f) {
        if (this.isTransitioning) {
            return;
        }
        this.transform.moveCamera(this.mapboxMap, CameraUpdateFactory.bearingTo(f), null);
        this.onCameraMoveInvalidateListener.onInvalidateCameraMove();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLatLng(LatLng latLng) {
        if (this.isTransitioning) {
            return;
        }
        this.transform.moveCamera(this.mapboxMap, CameraUpdateFactory.newLatLng(latLng), null);
        this.onCameraMoveInvalidateListener.onInvalidateCameraMove();
        if (this.adjustFocalPoint) {
            this.mapboxMap.uiSettings.setFocalPoint(this.mapboxMap.projection.nativeMapView.pixelForLatLng(latLng));
            this.adjustFocalPoint = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTilt(float f) {
        if (this.isTransitioning) {
            return;
        }
        this.transform.moveCamera(this.mapboxMap, CameraUpdateFactory.tiltTo(f), null);
        this.onCameraMoveInvalidateListener.onInvalidateCameraMove();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setZoom(float f) {
        if (this.isTransitioning) {
            return;
        }
        this.transform.moveCamera(this.mapboxMap, new CameraUpdateFactory.ZoomUpdate(3, f), null);
        this.onCameraMoveInvalidateListener.onInvalidateCameraMove();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void transitionToCurrentLocation(boolean z, Location location, long j, Double d, Double d2, Double d3, final OnLocationCameraTransitionListener onLocationCameraTransitionListener) {
        double bearing;
        boolean zImmediateAnimation;
        if (z || !isLocationTracking() || location == null) {
            if (onLocationCameraTransitionListener != null) {
                onLocationCameraTransitionListener.onLocationCameraTransitionFinished(this.cameraMode);
                return;
            }
            return;
        }
        this.isTransitioning = true;
        LatLng latLng = new LatLng(location);
        CameraPosition.Builder builder = new CameraPosition.Builder();
        builder.target = latLng;
        if (d != null) {
            builder.zoom = d.doubleValue();
        }
        if (d3 != null) {
            builder.tilt(d3.doubleValue());
        }
        if (d2 == null) {
            if (isLocationBearingTracking()) {
                bearing = this.cameraMode == 36 ? 0.0d : location.getBearing();
            }
            CameraUpdate cameraUpdateNewCameraPosition = CameraUpdateFactory.newCameraPosition(builder.build());
            MapboxMap.CancelableCallback cancelableCallback = new MapboxMap.CancelableCallback() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.1
                @Override // com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback
                public void onCancel() {
                    LocationCameraController locationCameraController = LocationCameraController.this;
                    locationCameraController.isTransitioning = false;
                    OnLocationCameraTransitionListener onLocationCameraTransitionListener2 = onLocationCameraTransitionListener;
                    if (onLocationCameraTransitionListener2 != null) {
                        onLocationCameraTransitionListener2.onLocationCameraTransitionCanceled(locationCameraController.cameraMode);
                    }
                }

                @Override // com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback
                public void onFinish() {
                    LocationCameraController locationCameraController = LocationCameraController.this;
                    locationCameraController.isTransitioning = false;
                    OnLocationCameraTransitionListener onLocationCameraTransitionListener2 = onLocationCameraTransitionListener;
                    if (onLocationCameraTransitionListener2 != null) {
                        onLocationCameraTransitionListener2.onLocationCameraTransitionFinished(locationCameraController.cameraMode);
                    }
                }
            };
            zImmediateAnimation = Utils.immediateAnimation(this.mapboxMap.projection, AbstractC50865Og0.A0Y(this.mapboxMap).target, latLng);
            Transform transform = this.transform;
            if (zImmediateAnimation) {
                transform.animateCamera(this.mapboxMap, cameraUpdateNewCameraPosition, (int) j, cancelableCallback);
                return;
            } else {
                transform.moveCamera(this.mapboxMap, cameraUpdateNewCameraPosition, cancelableCallback);
                return;
            }
        }
        bearing = d2.doubleValue();
        builder.bearing(bearing);
        CameraUpdate cameraUpdateNewCameraPosition2 = CameraUpdateFactory.newCameraPosition(builder.build());
        MapboxMap.CancelableCallback cancelableCallback2 = new MapboxMap.CancelableCallback() { // from class: com.mapbox.mapboxsdk.location.LocationCameraController.1
            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback
            public void onCancel() {
                LocationCameraController locationCameraController = LocationCameraController.this;
                locationCameraController.isTransitioning = false;
                OnLocationCameraTransitionListener onLocationCameraTransitionListener2 = onLocationCameraTransitionListener;
                if (onLocationCameraTransitionListener2 != null) {
                    onLocationCameraTransitionListener2.onLocationCameraTransitionCanceled(locationCameraController.cameraMode);
                }
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.CancelableCallback
            public void onFinish() {
                LocationCameraController locationCameraController = LocationCameraController.this;
                locationCameraController.isTransitioning = false;
                OnLocationCameraTransitionListener onLocationCameraTransitionListener2 = onLocationCameraTransitionListener;
                if (onLocationCameraTransitionListener2 != null) {
                    onLocationCameraTransitionListener2.onLocationCameraTransitionFinished(locationCameraController.cameraMode);
                }
            }
        };
        zImmediateAnimation = Utils.immediateAnimation(this.mapboxMap.projection, AbstractC50865Og0.A0Y(this.mapboxMap).target, latLng);
        Transform transform2 = this.transform;
        if (zImmediateAnimation) {
        }
    }

    public Set getAnimationListeners() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (isLocationTracking()) {
            AbstractC50866Og1.A1M(this.latLngValueListener, hashSetA0x, 1);
        }
        if (isLocationBearingTracking()) {
            AbstractC50866Og1.A1M(this.gpsBearingValueListener, hashSetA0x, 4);
        }
        if (isConsumingCompass()) {
            AbstractC50866Og1.A1M(this.compassBearingValueListener, hashSetA0x, 5);
        }
        AbstractC50866Og1.A1M(this.zoomValueListener, hashSetA0x, 7);
        AbstractC50866Og1.A1M(this.tiltValueListener, hashSetA0x, 8);
        return hashSetA0x;
    }

    public int getCameraMode() {
        return this.cameraMode;
    }

    public void initializeOptions(LocationComponentOptions locationComponentOptions) {
        this.options = locationComponentOptions;
        boolean z = locationComponentOptions.trackingGesturesManagement;
        C54021QmJ gesturesManager = this.mapboxMap.onGesturesManagerInteractionListener.getGesturesManager();
        if (z) {
            C54021QmJ c54021QmJ = this.internalGesturesManager;
            if (gesturesManager != c54021QmJ) {
                this.mapboxMap.setGesturesManager(c54021QmJ, true, true);
            }
            adjustGesturesThresholds();
            return;
        }
        C54021QmJ c54021QmJ2 = this.initialGesturesManager;
        if (gesturesManager != c54021QmJ2) {
            this.mapboxMap.setGesturesManager(c54021QmJ2, true, true);
        }
    }

    public boolean isConsumingCompass() {
        int i = this.cameraMode;
        return i == 32 || i == 16;
    }

    public boolean isTransitioning() {
        return this.isTransitioning;
    }

    public void setCameraMode(int i) {
        setCameraMode(i, null, 750L, null, null, null, null);
    }

    public void setCameraMode(int i, Location location, long j, Double d, Double d2, Double d3, OnLocationCameraTransitionListener onLocationCameraTransitionListener) {
        boolean zIsLocationTracking = isLocationTracking();
        this.cameraMode = i;
        if (i != 8) {
            this.mapboxMap.cancelTransitions();
        }
        adjustGesturesThresholds();
        notifyCameraTrackingChangeListener(zIsLocationTracking);
        transitionToCurrentLocation(zIsLocationTracking, location, j, d, d2, d3, onLocationCameraTransitionListener);
    }

    public LocationCameraController(Context context, MapboxMap mapboxMap, Transform transform, OnCameraTrackingChangedListener onCameraTrackingChangedListener, LocationComponentOptions locationComponentOptions, OnCameraMoveInvalidateListener onCameraMoveInvalidateListener) {
        this.mapboxMap = mapboxMap;
        this.transform = transform;
        this.initialGesturesManager = mapboxMap.onGesturesManagerInteractionListener.getGesturesManager();
        LocationGesturesManager locationGesturesManager = new LocationGesturesManager(context);
        this.internalGesturesManager = locationGesturesManager;
        this.moveGestureDetector = locationGesturesManager.moveGestureDetector;
        mapboxMap.addOnRotateListener(this.onRotateListener);
        mapboxMap.addOnFlingListener(this.onFlingListener);
        mapboxMap.addOnMoveListener(this.onMoveListener);
        this.internalCameraTrackingChangedListener = onCameraTrackingChangedListener;
        this.onCameraMoveInvalidateListener = onCameraMoveInvalidateListener;
        initializeOptions(locationComponentOptions);
    }
}
