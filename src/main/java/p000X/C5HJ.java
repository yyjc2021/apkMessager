package p000X;

import android.location.LocationManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5HJ */
/* loaded from: classes4.dex */
public final class C5HJ {
    public final C273418w A01 = C273518x.A00(132848);
    public final C273418w A02 = C273518x.A00(65777);
    public final long A00 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).AxI(36605168745324064L);

    public final boolean A00() {
        C0M4 c0m4;
        LocationManager locationManager;
        LocationManager locationManager2;
        try {
            c0m4 = this.A02.A00;
        } catch (IllegalArgumentException | SecurityException unused) {
        }
        if (((L77) c0m4.get()).A08("android.permission.ACCESS_FINE_LOCATION") && (locationManager2 = ((NNS) this.A01.A00.get()).A00) != null && locationManager2.isProviderEnabled("gps")) {
            return true;
        }
        if ((((L77) c0m4.get()).A08("android.permission.ACCESS_FINE_LOCATION") || ((L77) c0m4.get()).A08("android.permission.ACCESS_COARSE_LOCATION")) && (locationManager = ((NNS) C273418w.A0D(this.A01)).A00) != null) {
            if (locationManager.isProviderEnabled("network")) {
                return true;
            }
        }
        return false;
    }
}
