package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.mapbox.mapboxsdk.location.LocationComponent;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.maps.Style;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.RGh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54645RGh implements Style.OnStyleLoaded {

    /* renamed from: $t */
    public final int f3204$t;
    public final Object A00;
    public final boolean A01;

    public C54645RGh(int i, Object obj, boolean z) {
        this.f3204$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // com.mapbox.mapboxsdk.maps.Style.OnStyleLoaded
    public void onStyleLoaded(Style style) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f3204$t != 0) {
            MapboxMap mapboxMap = (MapboxMap) this.A00;
            mapboxMap.locationComponent.setLocationComponentEnabled(this.A01);
            return;
        }
        ReqContext reqContextA04 = C03H.A04("", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(82)));
        try {
            C54417R4z c54417R4z = (C54417R4z) this.A00;
            LocationComponent locationComponent = c54417R4z.A04.locationComponent;
            final boolean z = this.A01;
            locationComponent.setLocationComponentEnabled(z);
            c54417R4z.A02.getMapAsync(new OnMapReadyCallback() { // from class: X.RGa
                @Override // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
                public final void onMapReady(MapboxMap mapboxMap2) {
                    mapboxMap2.getStyle(new C54645RGh(1, mapboxMap2, z));
                }
            });
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
