package p000X;

import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class RGB implements MapboxMap.OnCameraIdleListener {
    public InterfaceC56082RvX A00;
    public CameraPosition A01;
    public MapboxMap A02;

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraIdleListener
    public void onCameraIdle() {
        CameraPosition cameraPosition;
        LatLng latLng;
        InterfaceC56082RvX interfaceC56082RvX;
        String str;
        if (this.A00 == null || (cameraPosition = this.A01) == null || (latLng = cameraPosition.target) == null) {
            return;
        }
        double d = cameraPosition.zoom;
        double d2 = cameraPosition.bearing;
        MapboxMap mapboxMap = this.A02;
        this.A01 = AbstractC50865Og0.A0Y(mapboxMap);
        LatLngBounds latLngBounds = mapboxMap.projection.getVisibleRegion(true).latLngBounds;
        if (latLngBounds != null) {
            double d3 = latLng.latitude;
            CameraPosition cameraPosition2 = this.A01;
            LatLng latLng2 = cameraPosition2.target;
            double dAbs = Math.abs((d3 - latLng2.latitude) / latLngBounds.getLatitudeSpan());
            double dAbs2 = Math.abs((latLng.longitude - latLng2.longitude) / latLngBounds.getLongitudeSpan());
            if (d2 != cameraPosition2.bearing) {
                interfaceC56082RvX = this.A00;
                str = "rotate";
            } else if (AbstractC50863Ofy.A00(d, cameraPosition2.zoom) > 0.005d) {
                interfaceC56082RvX = this.A00;
                str = "zoom";
            } else {
                if (dAbs <= 0.01d && dAbs2 <= 0.01d) {
                    return;
                }
                interfaceC56082RvX = this.A00;
                str = "pan";
            }
            interfaceC56082RvX.Cv4(str);
        }
    }
}
