package p000X;

import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QSp {
    public static CameraPosition A00(com.mapbox.mapboxsdk.camera.CameraPosition cameraPosition) {
        if (cameraPosition == null) {
            return null;
        }
        float f = (float) cameraPosition.bearing;
        LatLng latLngA01 = A01(cameraPosition.target);
        float f2 = (float) cameraPosition.tilt;
        float f3 = (float) cameraPosition.zoom;
        CameraPosition cameraPosition2 = new CameraPosition();
        cameraPosition2.A03 = latLngA01;
        cameraPosition2.A02 = f3;
        cameraPosition2.A01 = f2;
        cameraPosition2.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cameraPosition2;
    }

    public static LatLng A01(com.mapbox.mapboxsdk.geometry.LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return new LatLng(latLng.latitude, latLng.longitude);
    }
}
