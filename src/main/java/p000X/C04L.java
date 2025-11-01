package p000X;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.04L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04L implements InterfaceC21340rU {
    public final C19740oc A00;
    public final EnumC22360tE A01;
    public final Application A02;

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0K;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        this.A02.registerComponentCallbacks(new ComponentCallbacks2() { // from class: X.04M
            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i) {
                if (i >= 80 || (i >= 10 && i <= 15)) {
                    C04L c04l = this.A00;
                    synchronized (c04l.A01) {
                        C19700oY c19700oY = new C19700oY(null);
                        C19740oc c19740oc = c04l.A00;
                        c19740oc.A09(c19700oY, EnumC20320pd.CRITICAL_REPORT, c04l);
                        c19740oc.A09(c19700oY, EnumC20320pd.LARGE_REPORT, c04l);
                    }
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }
        });
    }

    public C04L(Application application, C19740oc c19740oc, EnumC22360tE enumC22360tE) {
        this.A02 = application;
        this.A01 = enumC22360tE;
        this.A00 = c19740oc;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
