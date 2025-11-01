package p000X;

import com.mapbox.mapboxsdk.location.LocationComponent;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QWS {
    public long A01 = 1000;
    public long A00 = 1000;

    public QWS() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static CopyOnWriteArrayList A00(LocationComponent locationComponent) {
        locationComponent.internalLocationEngineProvider = new LocationComponent.InternalLocationEngineProvider();
        locationComponent.locationEngineRequest = new QWS();
        locationComponent.currentLocationEngineListener = new LocationComponent.CurrentLocationEngineCallback(locationComponent);
        locationComponent.lastLocationEngineListener = new LocationComponent.LastLocationEngineCallback(locationComponent);
        return new CopyOnWriteArrayList();
    }
}
