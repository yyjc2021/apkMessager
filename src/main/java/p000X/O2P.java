package p000X;

import android.location.Location;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class O2P implements OVJ {
    public final /* synthetic */ Location A00;

    public O2P(Location location) {
        this.A00 = location;
    }

    @Override // p000X.OVJ
    public final /* bridge */ /* synthetic */ void Bm7(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Location location = this.A00;
        O2E o2e = (O2E) ((OSQ) obj);
        ReqContext reqContextA04 = C03H.A04("GooglePlayFbLocationManager_onLocationChanged", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(129)));
        try {
            C46175Lsk c46175Lsk = o2e.A00;
            synchronized (c46175Lsk) {
                C48673NGf c48673NGfA00 = C48673NGf.A00(location);
                if (c48673NGfA00 != null) {
                    c46175Lsk.A0J(c48673NGfA00);
                    String str = ((NPn) c46175Lsk).A04;
                    Boolean boolA0g = C18N.A0g();
                    Long lValueOf = Long.valueOf(c46175Lsk.A09(c48673NGfA00));
                    C59522mu c59522mu = c46175Lsk.A0A;
                    if (c59522mu != null) {
                        c59522mu.A00.A00("reportGeoApiInternalUse", new RunnableC73943aI(c59522mu, boolA0g, lValueOf, "GooglePlayFbLocationManager", "onLocationUpdate", str, "ContinuousSubscription", "GooglePlayLocationProvider"));
                    }
                    C48202Mvr c48202Mvr = c46175Lsk.A01;
                    if (c48202Mvr == null || c48202Mvr.A02 != 1) {
                        C48202Mvr c48202Mvr2 = ((NPn) c46175Lsk).A02;
                        if (c48202Mvr2 != null) {
                            if (c48202Mvr2.A0B) {
                                C46175Lsk.A00(c46175Lsk, true);
                            }
                        }
                    } else {
                        c46175Lsk.A0B();
                    }
                }
            }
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
