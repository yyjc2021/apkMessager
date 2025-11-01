package com.mapbox.mapboxsdk.location;

import android.content.Context;
import android.hardware.SensorManager;
import android.location.Location;
import android.os.Looper;
import android.os.SystemClock;
import android.view.WindowManager;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.maps.Transform;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AbstractC47439Mi9;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC50867Og2;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C47869Mpe;
import p000X.InterfaceC55885Rrg;
import p000X.OXI;
import p000X.QWS;

/* loaded from: classes10.dex */
public final class LocationComponent {
    public static final double MAPBOX_MAP_MAX_ZOOM_METERS_PER_PIXEL = 0.019d;
    public static final String TAG = "Mbgl-LocationComponent";
    public OnCameraTrackingChangedListener cameraTrackingChangedListener;
    public CompassEngine compassEngine;
    public CompassListener compassListener;
    public OXI currentLocationEngineListener;
    public final MapboxMap.OnDeveloperAnimationListener developerAnimationListener;
    public long fastestInterval;
    public InternalLocationEngineProvider internalLocationEngineProvider;
    public boolean isComponentInitialized;
    public boolean isComponentStarted;
    public boolean isEnabled;
    public boolean isLayerReady;
    public boolean isListeningToCompass;
    public CameraPosition lastCameraPosition;
    public Location lastLocation;
    public OXI lastLocationEngineListener;
    public long lastUpdateTime;
    public LocationAnimatorCoordinator locationAnimatorCoordinator;
    public LocationCameraController locationCameraController;
    public InterfaceC55885Rrg locationEngine;
    public QWS locationEngineRequest;
    public LocationLayerController locationLayerController;
    public String locationSubscriptionId;
    public final MapboxMap mapboxMap;
    public MapboxMap.OnCameraIdleListener onCameraIdleListener;
    public OnCameraMoveInvalidateListener onCameraMoveInvalidateListener;
    public MapboxMap.OnCameraMoveListener onCameraMoveListener;
    public OnLocationStaleListener onLocationStaleListener;
    public MapboxMap.OnMapClickListener onMapClickListener;
    public MapboxMap.OnMapLongClickListener onMapLongClickListener;
    public LocationComponentOptions options;
    public OnRenderModeChangedListener renderModeChangedListener;
    public StaleStateManager staleStateManager;
    public Style style;
    public final Transform transform;
    public final CopyOnWriteArrayList onLocationStaleListeners = QWS.A00(this);
    public final CopyOnWriteArrayList onLocationClickListeners = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onLocationLongClickListeners = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onCameraTrackingChangedListeners = AbstractC50863Ofy.A16();
    public final CopyOnWriteArrayList onRenderModeChangedListeners = AbstractC50863Ofy.A16();

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$1 */
    public class C04421 implements MapboxMap.OnCameraMoveListener {
        public C04421() {
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveListener
        public void onCameraMove() {
            LocationComponent.this.updateLayerOffsets(false);
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$10 */
    public class C044310 implements MapboxMap.OnDeveloperAnimationListener {
        public C044310() {
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnDeveloperAnimationListener
        public void onDeveloperAnimationStarted() {
            LocationComponent locationComponent = LocationComponent.this;
            if (locationComponent.isComponentInitialized && locationComponent.isEnabled) {
                locationComponent.setCameraMode(8, null);
            }
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$2 */
    public class C04442 implements MapboxMap.OnCameraIdleListener {
        public C04442() {
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraIdleListener
        public void onCameraIdle() {
            LocationComponent.this.updateLayerOffsets(false);
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$3 */
    public class C04453 implements MapboxMap.OnMapClickListener {
        public C04453() {
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener
        public boolean onMapClick(LatLng latLng) {
            if (LocationComponent.this.onLocationClickListeners.isEmpty() || !LocationComponent.this.locationLayerController.onMapClick(latLng)) {
                return false;
            }
            Iterator it = LocationComponent.this.onLocationClickListeners.iterator();
            while (it.hasNext()) {
                ((OnLocationClickListener) it.next()).onLocationComponentClick();
            }
            return true;
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$4 */
    public class C04464 implements MapboxMap.OnMapLongClickListener {
        public C04464() {
        }

        @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapLongClickListener
        public boolean onMapLongClick(LatLng latLng) {
            if (LocationComponent.this.onLocationLongClickListeners.isEmpty() || !LocationComponent.this.locationLayerController.onMapClick(latLng)) {
                return false;
            }
            Iterator it = LocationComponent.this.onLocationLongClickListeners.iterator();
            while (it.hasNext()) {
                ((OnLocationLongClickListener) it.next()).onLocationComponentLongClick();
            }
            return true;
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$5 */
    public class C04475 implements OnLocationStaleListener {
        public C04475() {
        }

        @Override // com.mapbox.mapboxsdk.location.OnLocationStaleListener
        public void onStaleStateChange(boolean z) {
            LocationComponent.this.locationLayerController.setLocationsStale(z);
            Iterator it = LocationComponent.this.onLocationStaleListeners.iterator();
            while (it.hasNext()) {
                ((OnLocationStaleListener) it.next()).onStaleStateChange(z);
            }
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$6 */
    public class C04486 implements OnCameraMoveInvalidateListener {
        public C04486() {
        }

        @Override // com.mapbox.mapboxsdk.location.OnCameraMoveInvalidateListener
        public void onInvalidateCameraMove() {
            LocationComponent.this.onCameraMoveListener.onCameraMove();
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$7 */
    public class C04497 implements CompassListener {
        public C04497() {
        }

        @Override // com.mapbox.mapboxsdk.location.CompassListener
        public void onCompassAccuracyChange(int i) {
        }

        @Override // com.mapbox.mapboxsdk.location.CompassListener
        public void onCompassChanged(float f) {
            LocationComponent.this.updateCompassHeading(f);
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$8 */
    public class C04508 implements OnCameraTrackingChangedListener {
        public C04508() {
        }

        @Override // com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener
        public void onCameraTrackingChanged(int i) {
            LocationComponent.this.locationAnimatorCoordinator.cancelZoomAnimation();
            LocationComponent.this.locationAnimatorCoordinator.cancelTiltAnimation();
            LocationComponent.this.updateAnimatorListenerHolders();
            LocationComponent locationComponent2 = LocationComponent.this;
            locationComponent2.locationAnimatorCoordinator.resetAllCameraAnimations(AbstractC50865Og0.A0Y(locationComponent2.mapboxMap), AnonymousClass001.A1P(LocationComponent.this.locationCameraController.cameraMode, 36));
            Iterator it = LocationComponent.this.onCameraTrackingChangedListeners.iterator();
            while (it.hasNext()) {
                ((OnCameraTrackingChangedListener) it.next()).onCameraTrackingChanged(i);
            }
        }

        @Override // com.mapbox.mapboxsdk.location.OnCameraTrackingChangedListener
        public void onCameraTrackingDismissed() {
            Iterator it = LocationComponent.this.onCameraTrackingChangedListeners.iterator();
            while (it.hasNext()) {
                ((OnCameraTrackingChangedListener) it.next()).onCameraTrackingDismissed();
            }
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.location.LocationComponent$9 */
    public class C04519 implements OnRenderModeChangedListener {
        public C04519() {
        }

        @Override // com.mapbox.mapboxsdk.location.OnRenderModeChangedListener
        public void onRenderModeChanged(int i) {
            LocationComponent.this.updateAnimatorListenerHolders();
            Iterator it = LocationComponent.this.onRenderModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((OnRenderModeChangedListener) it.next()).onRenderModeChanged(i);
            }
        }
    }

    public final class CurrentLocationEngineCallback implements OXI {
        public final WeakReference componentWeakReference;

        public CurrentLocationEngineCallback(LocationComponent locationComponent) {
            this.componentWeakReference = AbstractC93734aB.A1C(locationComponent);
        }

        @Override // p000X.OXI
        public void onFailure(Exception exc) {
            Logger.m432e(LocationComponent.TAG, "Failed to obtain location update", exc);
        }

        @Override // p000X.OXI
        public void onSuccess(C47869Mpe c47869Mpe) {
            LocationComponent locationComponent = (LocationComponent) this.componentWeakReference.get();
            if (locationComponent != null) {
                List list = c47869Mpe.A00;
                locationComponent.updateLocation(list.isEmpty() ? null : (Location) C18N.A0p(list), false);
            }
        }
    }

    public class InternalLocationEngineProvider {
        public InterfaceC55885Rrg getBestLocationEngine(Context context, boolean z) {
            return AbstractC47439Mi9.A00(context);
        }
    }

    public final class LastLocationEngineCallback implements OXI {
        public final WeakReference componentWeakReference;

        public LastLocationEngineCallback(LocationComponent locationComponent) {
            this.componentWeakReference = AbstractC93734aB.A1C(locationComponent);
        }

        @Override // p000X.OXI
        public void onFailure(Exception exc) {
            Logger.m432e(LocationComponent.TAG, "Failed to obtain last location update", exc);
        }

        @Override // p000X.OXI
        public void onSuccess(C47869Mpe c47869Mpe) {
            LocationComponent locationComponent = (LocationComponent) this.componentWeakReference.get();
            if (locationComponent != null) {
                List list = c47869Mpe.A00;
                locationComponent.updateLocation(list.isEmpty() ? null : (Location) C18N.A0p(list), true);
            }
        }
    }

    public LocationComponent(MapboxMap mapboxMap, Transform transform, List list, OXI oxi, OXI oxi2, LocationLayerController locationLayerController, LocationCameraController locationCameraController, LocationAnimatorCoordinator locationAnimatorCoordinator, StaleStateManager staleStateManager, CompassEngine compassEngine, InternalLocationEngineProvider internalLocationEngineProvider) {
        AbstractC50867Og2.A11(this);
        C044310 c044310 = new MapboxMap.OnDeveloperAnimationListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.10
            public C044310() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnDeveloperAnimationListener
            public void onDeveloperAnimationStarted() {
                LocationComponent locationComponent = LocationComponent.this;
                if (locationComponent.isComponentInitialized && locationComponent.isEnabled) {
                    locationComponent.setCameraMode(8, null);
                }
            }
        };
        this.developerAnimationListener = c044310;
        this.mapboxMap = mapboxMap;
        this.transform = transform;
        list.add(c044310);
        this.currentLocationEngineListener = oxi;
        this.lastLocationEngineListener = oxi2;
        this.locationLayerController = locationLayerController;
        this.locationCameraController = locationCameraController;
        this.locationAnimatorCoordinator = locationAnimatorCoordinator;
        this.staleStateManager = staleStateManager;
        this.compassEngine = compassEngine;
        this.internalLocationEngineProvider = internalLocationEngineProvider;
        this.isComponentInitialized = true;
    }

    private float calculateMaxZoomLevelRadius(Location location) {
        if (location == null) {
            return 0.0f;
        }
        double latitude = location.getLatitude();
        if (latitude >= 90.0d || latitude <= -90.0d) {
            return 0.0f;
        }
        return (float) ((location.getAccuracy() / 0.019d) * (1.0d / Math.cos(AbstractC50866Og1.A01(latitude))));
    }

    private void checkActivationState() {
        if (!this.isComponentInitialized) {
            throw new LocationComponentNotInitializedException();
        }
    }

    private void detachFromLocationUpdates(boolean z) {
        this.locationEngine.Cp2(this.currentLocationEngineListener);
    }

    private void disableLocationComponent() {
        this.isEnabled = false;
        onLocationLayerStop();
    }

    private void enableLocationComponent() {
        this.isEnabled = true;
        onLocationLayerStart();
    }

    private void initialize(Context context, Style style, LocationComponentOptions locationComponentOptions) {
        if (this.isComponentInitialized) {
            return;
        }
        this.isComponentInitialized = true;
        if (!style.fullyLoaded) {
            throw AnonymousClass001.A0P("Style is invalid, provide the most recently loaded one.");
        }
        this.style = style;
        this.options = locationComponentOptions;
        this.mapboxMap.addOnMapClickListener(this.onMapClickListener);
        this.mapboxMap.addOnMapLongClickListener(this.onMapLongClickListener);
        this.locationLayerController = new LocationLayerController(this.mapboxMap, style, new LayerSourceProvider(), new LayerFeatureProvider(), new LayerBitmapProvider(context), locationComponentOptions, this.renderModeChangedListener);
        this.locationCameraController = new LocationCameraController(context, this.mapboxMap, this.transform, this.cameraTrackingChangedListener, locationComponentOptions, this.onCameraMoveInvalidateListener);
        LocationAnimatorCoordinator locationAnimatorCoordinator = new LocationAnimatorCoordinator(this.mapboxMap.projection, MapboxAnimatorSetProvider.getInstance(), MapboxAnimatorProvider.getInstance());
        this.locationAnimatorCoordinator = locationAnimatorCoordinator;
        locationAnimatorCoordinator.durationMultiplier = locationComponentOptions.trackingAnimationDurationMultiplier;
        WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(context);
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        if (windowManagerA0X != null && sensorManager != null) {
            this.compassEngine = new LocationComponentCompassEngine(windowManagerA0X, sensorManager);
        }
        this.staleStateManager = new StaleStateManager(this.onLocationStaleListener, locationComponentOptions);
        updateMapWithOptions(locationComponentOptions);
        setRenderMode(18);
        setCameraMode(8, null);
        onLocationLayerStart();
    }

    private void initializeLocationEngine(Context context) {
        if (this.locationEngine != null) {
            detachFromLocationUpdates(true);
        }
        setLocationEngine(AbstractC47439Mi9.A00(context));
    }

    private void onLocationLayerStart() {
        if (this.isComponentInitialized && this.isComponentStarted) {
            MapboxMap mapboxMap = this.mapboxMap;
            if (mapboxMap.getStyle() != null) {
                if (!this.isLayerReady) {
                    this.isLayerReady = true;
                    mapboxMap.addOnCameraMoveListener(this.onCameraMoveListener);
                    this.mapboxMap.addOnCameraIdleListener(this.onCameraIdleListener);
                    if (this.options.enableStaleState) {
                        this.staleStateManager.onStart();
                    }
                }
                if (this.isEnabled) {
                    if (this.locationEngine != null) {
                        try {
                            subscribeToLocationUpdates(false);
                        } catch (SecurityException e) {
                            Logger.m432e(TAG, "Unable to request location updates", e);
                        }
                    }
                    setCameraMode(this.locationCameraController.cameraMode, null);
                    setLastLocation();
                    updateCompassListenerState(true);
                    setLastCompassHeading();
                }
            }
        }
    }

    private void onLocationLayerStop() {
        if (this.isComponentInitialized && this.isLayerReady && this.isComponentStarted) {
            this.isLayerReady = false;
            this.locationLayerController.hide();
            this.staleStateManager.onStop();
            if (this.compassEngine != null) {
                updateCompassListenerState(false);
            }
            this.locationAnimatorCoordinator.cancelAllAnimations();
            if (this.locationEngine != null) {
                detachFromLocationUpdates(false);
            }
            this.mapboxMap.removeOnCameraMoveListener(this.onCameraMoveListener);
            this.mapboxMap.removeOnCameraIdleListener(this.onCameraIdleListener);
        }
    }

    private void removeCompassListener(CompassEngine compassEngine) {
        if (this.isListeningToCompass) {
            this.isListeningToCompass = false;
            compassEngine.removeCompassListener(this.compassListener);
        }
    }

    private void setLastCompassHeading() {
        CompassEngine compassEngine = this.compassEngine;
        updateCompassHeading(compassEngine != null ? compassEngine.getLastHeading() : 0.0f);
    }

    private void setLastLocation() {
        InterfaceC55885Rrg interfaceC55885Rrg = this.locationEngine;
        if (interfaceC55885Rrg != null) {
            interfaceC55885Rrg.AvR(this.lastLocationEngineListener);
        } else {
            checkActivationState();
            updateLocation(this.lastLocation, true);
        }
    }

    private void showLocationLayerIfHidden() {
        LocationLayerController locationLayerController = this.locationLayerController;
        boolean z = locationLayerController.isHidden;
        if (this.isEnabled && this.isComponentStarted && z) {
            locationLayerController.show();
        }
    }

    private void subscribeToLocationUpdates(boolean z) {
        InterfaceC55885Rrg interfaceC55885Rrg = this.locationEngine;
        QWS qws = this.locationEngineRequest;
        interfaceC55885Rrg.CrN(Looper.getMainLooper(), this.currentLocationEngineListener, qws);
    }

    private void updateAccuracyRadius(Location location, boolean z) {
        this.locationAnimatorCoordinator.feedNewAccuracyRadius(calculateMaxZoomLevelRadius(location), z);
    }

    public void updateAnimatorListenerHolders() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(this.locationLayerController.getAnimationListeners());
        hashSetA0x.addAll(this.locationCameraController.getAnimationListeners());
        this.locationAnimatorCoordinator.updateAnimatorListenerHolders(hashSetA0x);
    }

    public void updateCompassHeading(float f) {
        this.locationAnimatorCoordinator.feedNewCompassBearing(f, AbstractC50865Og0.A0Y(this.mapboxMap));
    }

    private void updateCompassListenerState(boolean z) {
        CompassEngine compassEngine = this.compassEngine;
        if (compassEngine != null) {
            if (z) {
                if (!this.isComponentInitialized || !this.isComponentStarted || !this.isEnabled) {
                    return;
                }
                if (this.locationCameraController.isConsumingCompass() || this.locationLayerController.isConsumingCompass()) {
                    if (this.isListeningToCompass) {
                        return;
                    }
                    this.isListeningToCompass = true;
                    compassEngine.addCompassListener(this.compassListener);
                    return;
                }
            }
            removeCompassListener(compassEngine);
        }
    }

    public void updateLayerOffsets(boolean z) {
        CameraPosition cameraPositionA0Y = AbstractC50865Og0.A0Y(this.mapboxMap);
        CameraPosition cameraPosition = this.lastCameraPosition;
        if (cameraPosition == null || z) {
            this.lastCameraPosition = cameraPositionA0Y;
            this.locationLayerController.updateForegroundBearing((float) cameraPositionA0Y.bearing);
            this.locationLayerController.updateForegroundOffset(cameraPositionA0Y.tilt);
            checkActivationState();
            updateAccuracyRadius(this.lastLocation, true);
            return;
        }
        double d = cameraPositionA0Y.bearing;
        if (d != cameraPosition.bearing) {
            this.locationLayerController.updateForegroundBearing((float) d);
        }
        double d2 = cameraPositionA0Y.tilt;
        if (d2 != this.lastCameraPosition.tilt) {
            this.locationLayerController.updateForegroundOffset(d2);
        }
        if (cameraPositionA0Y.zoom != this.lastCameraPosition.zoom) {
            checkActivationState();
            updateAccuracyRadius(this.lastLocation, true);
        }
        this.lastCameraPosition = cameraPositionA0Y;
    }

    public void updateLocation(Location location, boolean z) {
        if (location != null) {
            if (this.isLayerReady) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - this.lastUpdateTime < this.fastestInterval) {
                    return;
                }
                this.lastUpdateTime = jElapsedRealtime;
                showLocationLayerIfHidden();
                if (!z) {
                    this.staleStateManager.updateLatestLocationTime();
                }
                CameraPosition cameraPositionA0Y = AbstractC50865Og0.A0Y(this.mapboxMap);
                checkActivationState();
                this.locationAnimatorCoordinator.feedNewLocation(location, cameraPositionA0Y, AnonymousClass001.A1P(this.locationCameraController.cameraMode, 36));
                updateAccuracyRadius(location, false);
            }
            this.lastLocation = location;
        }
    }

    private void updateMapWithOptions(LocationComponentOptions locationComponentOptions) {
        int[] iArr = locationComponentOptions.padding;
        if (iArr != null) {
            this.mapboxMap.setPadding(AbstractC50863Ofy.A0G(iArr), iArr[1], iArr[2], iArr[3]);
        }
    }

    public void addOnCameraTrackingChangedListener(OnCameraTrackingChangedListener onCameraTrackingChangedListener) {
        this.onCameraTrackingChangedListeners.add(onCameraTrackingChangedListener);
    }

    public void addOnLocationClickListener(OnLocationClickListener onLocationClickListener) {
        this.onLocationClickListeners.add(onLocationClickListener);
    }

    public void addOnLocationLongClickListener(OnLocationLongClickListener onLocationLongClickListener) {
        this.onLocationLongClickListeners.add(onLocationLongClickListener);
    }

    public void addOnLocationStaleListener(OnLocationStaleListener onLocationStaleListener) {
        this.onLocationStaleListeners.add(onLocationStaleListener);
    }

    public void addOnRenderModeChangedListener(OnRenderModeChangedListener onRenderModeChangedListener) {
        this.onRenderModeChangedListeners.add(onRenderModeChangedListener);
    }

    public void applyStyle(LocationComponentOptions locationComponentOptions) {
        checkActivationState();
        this.options = locationComponentOptions;
        if (this.mapboxMap.getStyle() != null) {
            this.locationLayerController.applyStyle(locationComponentOptions);
            this.locationCameraController.initializeOptions(locationComponentOptions);
            this.staleStateManager.setEnabled(locationComponentOptions.enableStaleState);
            this.staleStateManager.setDelayTime(locationComponentOptions.staleStateTimeout);
            LocationAnimatorCoordinator locationAnimatorCoordinator = this.locationAnimatorCoordinator;
            locationAnimatorCoordinator.durationMultiplier = locationComponentOptions.trackingAnimationDurationMultiplier;
            locationAnimatorCoordinator.compassAnimationEnabled = locationComponentOptions.compassAnimationEnabled;
            locationAnimatorCoordinator.accuracyAnimationEnabled = locationComponentOptions.accuracyAnimationEnabled;
            updateMapWithOptions(locationComponentOptions);
        }
    }

    public void cancelTiltWhileTrackingAnimation() {
        checkActivationState();
        this.locationAnimatorCoordinator.cancelTiltAnimation();
    }

    public void cancelZoomWhileTrackingAnimation() {
        checkActivationState();
        this.locationAnimatorCoordinator.cancelZoomAnimation();
    }

    public void forceLocationUpdate(Location location) {
        checkActivationState();
        updateLocation(location, false);
    }

    public int getCameraMode() {
        checkActivationState();
        return this.locationCameraController.cameraMode;
    }

    public CompassEngine getCompassEngine() {
        checkActivationState();
        return this.compassEngine;
    }

    public Location getLastKnownLocation() {
        checkActivationState();
        return this.lastLocation;
    }

    public LocationComponentOptions getLocationComponentOptions() {
        checkActivationState();
        return this.options;
    }

    public InterfaceC55885Rrg getLocationEngine() {
        checkActivationState();
        return this.locationEngine;
    }

    public QWS getLocationEngineRequest() {
        checkActivationState();
        return this.locationEngineRequest;
    }

    public int getRenderMode() {
        checkActivationState();
        return this.locationLayerController.renderMode;
    }

    public boolean isLocationComponentActivated() {
        return this.isComponentInitialized;
    }

    public boolean isLocationComponentEnabled() {
        checkActivationState();
        return this.isEnabled;
    }

    public void onDestroy() {
    }

    public void onFinishLoadingStyle() {
        if (this.isComponentInitialized) {
            Style style = this.mapboxMap.getStyle();
            this.style = style;
            this.locationLayerController.initializeComponents(style, this.options);
            this.locationCameraController.initializeOptions(this.options);
            onLocationLayerStart();
        }
    }

    public void onStart() {
        this.isComponentStarted = true;
        onLocationLayerStart();
    }

    public void onStartLoadingMap() {
        onLocationLayerStop();
    }

    public void onStop() {
        onLocationLayerStop();
        this.isComponentStarted = false;
    }

    public void removeOnCameraTrackingChangedListener(OnCameraTrackingChangedListener onCameraTrackingChangedListener) {
        this.onCameraTrackingChangedListeners.remove(onCameraTrackingChangedListener);
    }

    public void removeOnLocationClickListener(OnLocationClickListener onLocationClickListener) {
        this.onLocationClickListeners.remove(onLocationClickListener);
    }

    public void removeOnLocationLongClickListener(OnLocationLongClickListener onLocationLongClickListener) {
        this.onLocationLongClickListeners.remove(onLocationLongClickListener);
    }

    public void removeOnLocationStaleListener(OnLocationStaleListener onLocationStaleListener) {
        this.onLocationStaleListeners.remove(onLocationStaleListener);
    }

    public void removeRenderModeChangedListener(OnRenderModeChangedListener onRenderModeChangedListener) {
        this.onRenderModeChangedListeners.remove(onRenderModeChangedListener);
    }

    public void setCameraMode(int i) {
        setCameraMode(i, null);
    }

    public void setCompassEngine(CompassEngine compassEngine) {
        checkActivationState();
        if (this.compassEngine != null) {
            updateCompassListenerState(false);
        }
        this.compassEngine = compassEngine;
        updateCompassListenerState(true);
    }

    public void setLocationComponentEnabled(boolean z) {
        checkActivationState();
        if (z) {
            enableLocationComponent();
        } else {
            disableLocationComponent();
        }
    }

    public void setLocationEngine(InterfaceC55885Rrg interfaceC55885Rrg) {
        checkActivationState();
        if (this.locationEngine != null) {
            detachFromLocationUpdates(true);
            this.locationEngine = null;
        }
        if (interfaceC55885Rrg == null) {
            this.fastestInterval = 0L;
            return;
        }
        this.fastestInterval = this.locationEngineRequest.A00;
        this.locationEngine = interfaceC55885Rrg;
        if (this.isLayerReady && this.isEnabled) {
            setLastLocation();
            subscribeToLocationUpdates(true);
        }
    }

    public void setLocationEngineRequest(QWS qws) {
        checkActivationState();
        this.locationEngineRequest = qws;
        setLocationEngine(this.locationEngine);
    }

    public void setMaxAnimationFps(int i) {
        checkActivationState();
        this.locationAnimatorCoordinator.setMaxAnimationFps(i);
    }

    public void setRenderMode(int i) {
        checkActivationState();
        this.locationLayerController.setRenderMode(i);
        updateLayerOffsets(true);
        updateCompassListenerState(true);
    }

    public void tiltWhileTracking(double d) {
        checkActivationState();
        tiltWhileTracking(d, LocationComponentConstants.DEFAULT_TRACKING_TILT_ANIM_DURATION, null);
    }

    public void zoomWhileTracking(double d) {
        checkActivationState();
        zoomWhileTracking(d, 750L, null);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, int i) {
        activateLocationComponent(context, style, LocationComponentOptions.createFromAttributes(context, i));
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, InterfaceC55885Rrg interfaceC55885Rrg, QWS qws, int i) {
        activateLocationComponent(context, style, interfaceC55885Rrg, qws, LocationComponentOptions.createFromAttributes(context, i));
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, boolean z, QWS qws, LocationComponentOptions locationComponentOptions) {
        setLocationEngineRequest(qws);
        if (z) {
            activateLocationComponent(context, style, locationComponentOptions);
        } else {
            activateLocationComponent(context, style, (InterfaceC55885Rrg) null, locationComponentOptions);
        }
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style) {
        activateLocationComponent(context, style, LocationComponentOptions.createFromAttributes(context, 2132739869));
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, InterfaceC55885Rrg interfaceC55885Rrg) {
        activateLocationComponent(context, style, interfaceC55885Rrg, 2132739869);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, InterfaceC55885Rrg interfaceC55885Rrg, QWS qws, LocationComponentOptions locationComponentOptions) {
        initialize(context, style, locationComponentOptions);
        setLocationEngineRequest(qws);
        setLocationEngine(interfaceC55885Rrg);
        applyStyle(locationComponentOptions);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, InterfaceC55885Rrg interfaceC55885Rrg, LocationComponentOptions locationComponentOptions) {
        initialize(context, style, locationComponentOptions);
        setLocationEngine(interfaceC55885Rrg);
        applyStyle(locationComponentOptions);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, LocationComponentOptions locationComponentOptions) {
        initialize(context, style, locationComponentOptions);
        initializeLocationEngine(context);
        applyStyle(locationComponentOptions);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, InterfaceC55885Rrg interfaceC55885Rrg, QWS qws) {
        activateLocationComponent(context, style, interfaceC55885Rrg, qws, 2132739869);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, InterfaceC55885Rrg interfaceC55885Rrg, int i) {
        activateLocationComponent(context, style, interfaceC55885Rrg, LocationComponentOptions.createFromAttributes(context, i));
    }

    public void activateLocationComponent(LocationComponentActivationOptions locationComponentActivationOptions) {
        LocationComponentOptions locationComponentOptionsCreateFromAttributes = locationComponentActivationOptions.locationComponentOptions;
        if (locationComponentOptionsCreateFromAttributes == null) {
            int i = locationComponentActivationOptions.styleRes;
            if (i == 0) {
                i = 2132739869;
            }
            locationComponentOptionsCreateFromAttributes = LocationComponentOptions.createFromAttributes(locationComponentActivationOptions.context, i);
        }
        initialize(locationComponentActivationOptions.context, locationComponentActivationOptions.style, locationComponentOptionsCreateFromAttributes);
        applyStyle(locationComponentOptionsCreateFromAttributes);
        QWS qws = locationComponentActivationOptions.locationEngineRequest;
        if (qws != null) {
            setLocationEngineRequest(qws);
        }
        this.locationSubscriptionId = locationComponentActivationOptions.locationSubscriptionId;
        InterfaceC55885Rrg interfaceC55885Rrg = locationComponentActivationOptions.locationEngine;
        if (interfaceC55885Rrg == null) {
            if (locationComponentActivationOptions.useDefaultLocationEngine) {
                initializeLocationEngine(locationComponentActivationOptions.context);
                return;
            }
            interfaceC55885Rrg = null;
        }
        setLocationEngine(interfaceC55885Rrg);
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, boolean z) {
        if (z) {
            activateLocationComponent(context, style, 2132739869);
        } else {
            activateLocationComponent(context, style, (InterfaceC55885Rrg) null, 2132739869);
        }
    }

    @Deprecated
    public void activateLocationComponent(Context context, Style style, boolean z, QWS qws) {
        setLocationEngineRequest(qws);
        if (z) {
            activateLocationComponent(context, style, 2132739869);
        } else {
            activateLocationComponent(context, style, (InterfaceC55885Rrg) null, 2132739869);
        }
    }

    public class CameraTransitionListener implements OnLocationCameraTransitionListener {
        public final OnLocationCameraTransitionListener externalListener;

        public CameraTransitionListener(OnLocationCameraTransitionListener onLocationCameraTransitionListener) {
            this.externalListener = onLocationCameraTransitionListener;
        }

        private void reset(int i) {
            LocationComponent locationComponent = LocationComponent.this;
            locationComponent.locationAnimatorCoordinator.resetAllCameraAnimations(AbstractC50865Og0.A0Y(locationComponent.mapboxMap), AnonymousClass001.A1P(i, 36));
        }

        @Override // com.mapbox.mapboxsdk.location.OnLocationCameraTransitionListener
        public void onLocationCameraTransitionCanceled(int i) {
            OnLocationCameraTransitionListener onLocationCameraTransitionListener = this.externalListener;
            if (onLocationCameraTransitionListener != null) {
                onLocationCameraTransitionListener.onLocationCameraTransitionCanceled(i);
            }
            reset(i);
        }

        @Override // com.mapbox.mapboxsdk.location.OnLocationCameraTransitionListener
        public void onLocationCameraTransitionFinished(int i) {
            OnLocationCameraTransitionListener onLocationCameraTransitionListener = this.externalListener;
            if (onLocationCameraTransitionListener != null) {
                onLocationCameraTransitionListener.onLocationCameraTransitionFinished(i);
            }
            reset(i);
        }

        public /* synthetic */ CameraTransitionListener(LocationComponent locationComponent, OnLocationCameraTransitionListener onLocationCameraTransitionListener, C04421 c04421) {
            this(onLocationCameraTransitionListener);
        }
    }

    public LocationComponent(MapboxMap mapboxMap, Transform transform, List list) {
        AbstractC50867Og2.A11(this);
        C044310 c044310 = new MapboxMap.OnDeveloperAnimationListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.10
            public C044310() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnDeveloperAnimationListener
            public void onDeveloperAnimationStarted() {
                LocationComponent locationComponent = LocationComponent.this;
                if (locationComponent.isComponentInitialized && locationComponent.isEnabled) {
                    locationComponent.setCameraMode(8, null);
                }
            }
        };
        this.developerAnimationListener = c044310;
        this.mapboxMap = mapboxMap;
        this.transform = transform;
        list.add(c044310);
    }

    public void applyStyle(Context context, int i) {
        checkActivationState();
        applyStyle(LocationComponentOptions.createFromAttributes(context, i));
    }

    public void setCameraMode(int i, OnLocationCameraTransitionListener onLocationCameraTransitionListener) {
        setCameraMode(i, 750L, null, null, null, onLocationCameraTransitionListener);
    }

    public void tiltWhileTracking(double d, long j, MapboxMap.CancelableCallback cancelableCallback) {
        checkActivationState();
        if (this.isLayerReady) {
            checkActivationState();
            if (this.locationCameraController.cameraMode == 8) {
                Logger.m431e(TAG, String.format("%s%s", "LocationComponent#tiltWhileTracking method can only be used", " when a camera mode other than CameraMode#NONE is engaged."));
            } else {
                this.locationAnimatorCoordinator.feedNewTilt(d, AbstractC50865Og0.A0Y(this.mapboxMap), j, cancelableCallback);
            }
        }
    }

    public void zoomWhileTracking(double d, long j, MapboxMap.CancelableCallback cancelableCallback) {
        checkActivationState();
        if (this.isLayerReady) {
            checkActivationState();
            if (this.locationCameraController.cameraMode == 8) {
                Logger.m431e(TAG, String.format("%s%s", "LocationComponent#zoomWhileTracking method can only be used", " when a camera mode other than CameraMode#NONE is engaged."));
            } else {
                this.locationAnimatorCoordinator.feedNewZoomLevel(d, AbstractC50865Og0.A0Y(this.mapboxMap), j, cancelableCallback);
            }
        }
    }

    public LocationComponent() {
        AbstractC50867Og2.A11(this);
        this.developerAnimationListener = new MapboxMap.OnDeveloperAnimationListener() { // from class: com.mapbox.mapboxsdk.location.LocationComponent.10
            public C044310() {
            }

            @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnDeveloperAnimationListener
            public void onDeveloperAnimationStarted() {
                LocationComponent locationComponent = LocationComponent.this;
                if (locationComponent.isComponentInitialized && locationComponent.isEnabled) {
                    locationComponent.setCameraMode(8, null);
                }
            }
        };
        this.mapboxMap = null;
        this.transform = null;
    }

    public void setCameraMode(int i, long j, Double d, Double d2, Double d3, OnLocationCameraTransitionListener onLocationCameraTransitionListener) {
        checkActivationState();
        this.locationCameraController.setCameraMode(i, this.lastLocation, j, d, d2, d3, new CameraTransitionListener(onLocationCameraTransitionListener));
        updateCompassListenerState(true);
    }

    public void tiltWhileTracking(double d, long j) {
        checkActivationState();
        tiltWhileTracking(d, j, null);
    }

    public void zoomWhileTracking(double d, long j) {
        checkActivationState();
        zoomWhileTracking(d, j, null);
    }
}
