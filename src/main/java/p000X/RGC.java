package p000X;

import android.view.View;
import com.facebook.maps.FbMapViewDelegate;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class RGC implements MapboxMap.OnCameraIdleListener {
    public final /* synthetic */ FbMapViewDelegate A00;

    public RGC(FbMapViewDelegate fbMapViewDelegate) {
        this.A00 = fbMapViewDelegate;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraIdleListener
    public void onCameraIdle() {
        FbMapViewDelegate fbMapViewDelegate = this.A00;
        C27951Br c27951Br = (C27951Br) fbMapViewDelegate.A06.get();
        Object obj = fbMapViewDelegate.A00;
        c27951Br.A01((obj == null || fbMapViewDelegate.A01.A04 != EnumC39989IyE.MAPBOX) ? null : (View) obj);
    }
}
