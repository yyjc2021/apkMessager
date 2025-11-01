package p000X;

import android.view.View;
import com.facebook.maps.FbMapViewDelegate;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes10.dex */
public final class RGH implements MapboxMap.OnCameraMoveStartedListener {
    public final /* synthetic */ FbMapViewDelegate A00;

    public RGH(FbMapViewDelegate fbMapViewDelegate) {
        this.A00 = fbMapViewDelegate;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnCameraMoveStartedListener
    public void onCameraMoveStarted(int i) {
        FbMapViewDelegate fbMapViewDelegate = this.A00;
        C27951Br c27951Br = (C27951Br) fbMapViewDelegate.A06.get();
        Integer num = C0RG.A09;
        Object obj = fbMapViewDelegate.A00;
        c27951Br.A02((obj == null || fbMapViewDelegate.A01.A04 != EnumC39989IyE.MAPBOX) ? null : (View) obj, num);
    }
}
