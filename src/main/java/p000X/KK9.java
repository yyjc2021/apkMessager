package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap;

/* loaded from: classes8.dex */
public final class KK9 implements MapboxMap.OnMapClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LiveLocationActiveXMAView A01;

    public KK9(FbUserSession fbUserSession, LiveLocationActiveXMAView liveLocationActiveXMAView) {
        this.A01 = liveLocationActiveXMAView;
        this.A00 = fbUserSession;
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener
    public boolean onMapClick(LatLng latLng) {
        LiveLocationActiveXMAView.A02(this.A01);
        return false;
    }
}
