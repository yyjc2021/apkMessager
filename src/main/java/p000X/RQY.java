package p000X;

import android.util.Pair;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.maps.ttrc.common.MapboxTTRC;

/* loaded from: classes10.dex */
public final class RQY implements Runnable {
    public static final String __redex_internal_original_name = "MapLogger$1";
    public final /* synthetic */ InterfaceC44620Kze A00;
    public final /* synthetic */ R1X A01;

    public RQY(InterfaceC44620Kze interfaceC44620Kze, R1X r1x) {
        this.A01 = r1x;
        this.A00 = interfaceC44620Kze;
    }

    @Override // java.lang.Runnable
    public void run() {
        LatLngBounds latLngBoundsA00 = C53598QQw.A00(this.A00);
        R1X r1x = this.A01;
        C06D.A02(r1x.A05);
        CameraPosition cameraPositionAdd = r1x.A05.Add();
        float f = cameraPositionAdd == null ? Float.MIN_VALUE : cameraPositionAdd.A02;
        C0SN c0sn = QBX.A00;
        C24750yX.A0G(latLngBoundsA00, 0);
        LatLng latLng = latLngBoundsA00.A00;
        double d = latLng.A00;
        LatLng latLng2 = latLngBoundsA00.A01;
        double d2 = latLng2.A00;
        double d3 = latLng.A01;
        double d4 = latLng2.A01;
        double d5 = f;
        synchronized (MapboxTTRC.class) {
            if (MapboxTTRC.sTTRCTrace != null) {
                int iFloor = (int) Math.floor(d5);
                Pair pairProjectCoordinateToTile = MapboxTTRC.projectCoordinateToTile(d, d4, iFloor);
                Pair pairProjectCoordinateToTile2 = MapboxTTRC.projectCoordinateToTile(d2, d3, iFloor);
                long jFloor = ((((int) Math.floor(((Double) pairProjectCoordinateToTile2.second).doubleValue())) - ((int) Math.floor(((Double) pairProjectCoordinateToTile.second).doubleValue()))) + 1) * ((((int) Math.floor(((Double) pairProjectCoordinateToTile2.first).doubleValue())) - ((int) Math.floor(((Double) pairProjectCoordinateToTile.first).doubleValue()))) + 1);
                if (jFloor < 1 || jFloor > 9) {
                    MapboxTTRC.sFbErrorReporter.DBI("MapboxTTRC", AbstractC10760Rg.A0W("Bad expected tile count ", jFloor));
                    MapboxTTRC.sTTRCTrace.Bib("midgard_tile_error", true);
                    jFloor = 1;
                }
                C52681PrZ c52681PrZ = MapboxTTRC.sMidgardRequestTracker;
                int i = (int) jFloor;
                synchronized (c52681PrZ.A03) {
                    c52681PrZ.A00 = i;
                    c52681PrZ.A02 = iFloor;
                }
                MapboxTTRC.sTTRCTrace.BiZ("midgard_request_count", jFloor);
            }
        }
    }
}
