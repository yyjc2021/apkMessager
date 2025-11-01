package p000X;

import com.facebook.maps.ttrc.common.MapboxTTRC;
import com.mapbox.mapboxsdk.maps.MapView;

/* loaded from: classes10.dex */
public final class RG4 implements MapView.OnDidFailLoadingMapListener {
    public final /* synthetic */ C54417R4z A00;
    public final /* synthetic */ R1X A01;

    public RG4(C54417R4z c54417R4z, R1X r1x) {
        this.A00 = c54417R4z;
        this.A01 = r1x;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapView.OnDidFailLoadingMapListener
    public void onDidFailLoadingMap(String str) {
        C0SN c0sn = QBX.A00;
        C24750yX.A0G(str, 0);
        MapboxTTRC.fail(AbstractC10760Rg.A0Z("failed to load map: ", str));
    }
}
