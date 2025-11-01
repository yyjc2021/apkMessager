package p000X;

import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.LocationComponent;
import com.mapbox.mapboxsdk.location.LocationComponentActivationOptions;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.maps.Style;
import redex.C$StoreFenceHelper;

/* renamed from: X.RGb */
/* loaded from: classes10.dex */
public final class C54643RGb implements OnMapReadyCallback {

    /* renamed from: $t */
    public final int f3201$t;
    public final Object A00;

    public C54643RGb(PaU paU, int i) {
        this.f3201$t = i;
        this.A00 = paU;
    }

    @Override // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
    public final void onMapReady(final MapboxMap mapboxMap) {
        Style.OnStyleLoaded c54646RGi;
        switch (this.f3201$t) {
            case 0:
                final PaU paU = (PaU) this.A00;
                paU.addOnDidFinishRenderingMapListener(new MapView.OnDidFinishRenderingMapListener() { // from class: X.RG7
                    @Override // com.mapbox.mapboxsdk.maps.MapView.OnDidFinishRenderingMapListener
                    public final void onDidFinishRenderingMap(boolean z) {
                        C0M4 c0m4 = paU.A02;
                        Preconditions.checkNotNull(c0m4);
                        ((C467123s) c0m4.get()).A00("map_surface_load");
                    }
                });
                return;
            case 1:
                final PaU paU2 = (PaU) this.A00;
                mapboxMap.uiSettings.setAttributionEnabled(false);
                LocationComponentOptions.Builder builder = LocationComponentOptions.builder(paU2.getContext());
                builder.accuracyColor(-12888163);
                builder.foregroundTintColor = -12888163;
                builder.bearingTintColor = -12888163;
                builder.foregroundStaleTintColor = -12888163;
                builder.padding(mapboxMap.projection.contentPadding);
                final LocationComponentOptions locationComponentOptionsBuild = builder.build();
                C0M4 c0m4 = paU2.A03;
                Preconditions.checkNotNull(c0m4);
                final InterfaceC55885Rrg interfaceC55885Rrg = (InterfaceC55885Rrg) c0m4.get();
                if (interfaceC55885Rrg != null) {
                    c54646RGi = new Style.OnStyleLoaded() { // from class: X.RGj
                        @Override // com.mapbox.mapboxsdk.maps.Style.OnStyleLoaded
                        public final void onStyleLoaded(Style style) {
                            PaU paU3 = paU2;
                            MapboxMap mapboxMap2 = mapboxMap;
                            InterfaceC55885Rrg interfaceC55885Rrg2 = interfaceC55885Rrg;
                            LocationComponentOptions locationComponentOptions = locationComponentOptionsBuild;
                            paU3.A0A = true;
                            LocationComponent locationComponent = mapboxMap2.locationComponent;
                            LocationComponentActivationOptions.Builder builder2 = new LocationComponentActivationOptions.Builder(paU3.getContext(), style);
                            builder2.locationEngine = interfaceC55885Rrg2;
                            builder2.locationComponentOptions = locationComponentOptions;
                            locationComponent.activateLocationComponent(builder2.build());
                        }
                    };
                    break;
                } else {
                    C18960nH.A0F("AbstractMapboxMapView", "location engine not initialized, skipping location component setup");
                    return;
                }
            case 2:
                c54646RGi = new C54646RGi(mapboxMap, this.A00, 2);
                break;
            default:
                final PaU paU3 = (PaU) this.A00;
                RGB rgb = new RGB();
                rgb.A02 = mapboxMap;
                rgb.A01 = mapboxMap != null ? AbstractC50865Og0.A0Y(mapboxMap) : null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paU3.A07 = rgb;
                InterfaceC56082RvX interfaceC56082RvX = paU3.A01;
                if (interfaceC56082RvX != null) {
                    rgb.A00 = interfaceC56082RvX;
                }
                mapboxMap.addOnMapLongClickListener(new MapboxMap.OnMapLongClickListener() { // from class: X.RGS
                    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapLongClickListener
                    public final boolean onMapLongClick(LatLng latLng) {
                        InterfaceC56082RvX interfaceC56082RvX2 = paU3.A01;
                        if (interfaceC56082RvX2 == null) {
                            return false;
                        }
                        interfaceC56082RvX2.Cv4("gesture_single_long_tap");
                        return false;
                    }
                });
                mapboxMap.addOnMapClickListener(new MapboxMap.OnMapClickListener() { // from class: X.RGO
                    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener
                    public final boolean onMapClick(LatLng latLng) {
                        InterfaceC56082RvX interfaceC56082RvX2 = paU3.A01;
                        if (interfaceC56082RvX2 == null) {
                            return false;
                        }
                        interfaceC56082RvX2.Cv4("gesture_single_tap");
                        return false;
                    }
                });
                mapboxMap.addOnMapDoubleClickListener(new MapboxMap.OnMapDoubleClickListener() { // from class: X.RGR
                    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapDoubleClickListener
                    public final boolean onMapDoubleClick(LatLng latLng) {
                        InterfaceC56082RvX interfaceC56082RvX2 = paU3.A01;
                        if (interfaceC56082RvX2 == null) {
                            return false;
                        }
                        interfaceC56082RvX2.Cv4("gesture_double_tap");
                        return false;
                    }
                });
                mapboxMap.addOnCameraIdleListener(paU3.A07);
                return;
        }
        mapboxMap.getStyle(c54646RGi);
    }
}
