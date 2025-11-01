package p000X;

import com.facebook.maps.ttrc.common.MapboxTTRC;
import com.mapbox.mapboxsdk.maps.MapView;

/* loaded from: classes10.dex */
public final class RG5 implements MapView.OnDidFinishLoadingStyleListener {
    public final /* synthetic */ C54417R4z A00;
    public final /* synthetic */ R1X A01;

    public RG5(C54417R4z c54417R4z, R1X r1x) {
        this.A00 = c54417R4z;
        this.A01 = r1x;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapView.OnDidFinishLoadingStyleListener
    public void onDidFinishLoadingStyle() {
        C0SN c0sn = QBX.A00;
        synchronized (MapboxTTRC.class) {
            C4D5 c4d5 = MapboxTTRC.sTTRCTrace;
            if (c4d5 != null) {
                c4d5.DD5("style_loaded");
            }
        }
    }
}
