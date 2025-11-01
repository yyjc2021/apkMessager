package p000X;

import com.facebook.maps.ttrc.common.MapboxTTRC;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class RGI implements MapboxMap.OnCameraMoveStartedListener {
    public final /* synthetic */ C54417R4z A00;
    public final /* synthetic */ R1X A01;

    public RGI(C54417R4z c54417R4z, R1X r1x) {
        this.A00 = c54417R4z;
        this.A01 = r1x;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveStartedListener
    public void onCameraMoveStarted(int i) {
        if ((i != 1 ? i != 2 ? i != 3 ? C0RG.A0N : C0RG.A0C : C0RG.A01 : C0RG.A00) == C0RG.A00) {
            C0SN c0sn = QBX.A00;
            synchronized (MapboxTTRC.class) {
                C4D5 c4d5 = MapboxTTRC.sTTRCTrace;
                if (c4d5 == null) {
                    MapboxTTRC.clearTrace();
                } else {
                    c4d5.Bia("success_reason", "pan_map");
                    MapboxTTRC.sTTRCTrace.DD5("style_loaded");
                    MapboxTTRC.sTTRCTrace.DD5("midgard_data_done");
                    MapboxTTRC.sTTRCTrace.DD5("map_rendered");
                    MapboxTTRC.cancel("success");
                }
            }
        }
    }
}
