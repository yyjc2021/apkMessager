package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.mapbox.mapboxsdk.geometry.VisibleRegion;
import redex.C$StoreFenceHelper;

/* renamed from: X.PsR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52733PsR {
    public C53598QQw A00() {
        LatLngBounds latLngBounds;
        if (!(this instanceof C51767P1k)) {
            return ((C51766P1j) this).A00.A0F.A05();
        }
        VisibleRegion visibleRegion = ((C51767P1k) this).A00.getVisibleRegion(true);
        LatLng latLngA01 = QSp.A01(visibleRegion.nearLeft);
        LatLng latLngA012 = QSp.A01(visibleRegion.nearRight);
        LatLng latLngA013 = QSp.A01(visibleRegion.farLeft);
        LatLng latLngA014 = QSp.A01(visibleRegion.farRight);
        com.mapbox.mapboxsdk.geometry.LatLngBounds latLngBounds2 = visibleRegion.latLngBounds;
        if (latLngBounds2 != null) {
            latLngBounds2.getSouthWest();
            latLngBounds2.getNorthEast();
            latLngBounds = new LatLngBounds(QSp.A01(latLngBounds2.getSouthWest()), QSp.A01(latLngBounds2.getNorthEast()));
        } else {
            latLngBounds = null;
        }
        C53598QQw c53598QQw = new C53598QQw();
        c53598QQw.A02 = latLngA01;
        c53598QQw.A03 = latLngA012;
        c53598QQw.A00 = latLngA013;
        c53598QQw.A01 = latLngA014;
        c53598QQw.A04 = latLngBounds;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53598QQw;
    }
}
