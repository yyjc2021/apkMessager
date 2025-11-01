package p000X;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* loaded from: classes9.dex */
public final class NRK implements LocationListener {
    public final /* synthetic */ C46174Lsj A00;

    public NRK(C46174Lsj c46174Lsj) {
        this.A00 = c46174Lsj;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        C24750yX.A0G(location, 0);
        C46174Lsj c46174Lsj = this.A00;
        if (!location.hasAccuracy()) {
            location.setAccuracy(3333.0f);
        }
        C48673NGf c48673NGfA00 = C48673NGf.A00(location);
        if (c48673NGfA00 != null) {
            c46174Lsj.A0J(c48673NGfA00);
            String str = ((NPn) c46174Lsj).A04;
            String str2 = c46174Lsj.A04;
            Long lValueOf = Long.valueOf(c46174Lsj.A09(c48673NGfA00));
            C59522mu c59522mu = c46174Lsj.A0A;
            if (c59522mu != null) {
                c59522mu.A00.A00("reportGeoApiInternalUse", new RunnableC73943aI(c59522mu, false, lValueOf, "AndroidPlatformFbLocationManager", "onLocationChanged", str, str2, "AndroidPlatformLocationProvider"));
            }
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
