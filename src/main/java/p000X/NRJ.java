package p000X;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* loaded from: classes9.dex */
public final class NRJ implements LocationListener {
    public final /* synthetic */ MYM A00;

    public NRJ(MYM mym) {
        this.A00 = mym;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location != null) {
            if (!location.hasAccuracy()) {
                location.setAccuracy(3333.0f);
            }
            C48673NGf c48673NGfA00 = C48673NGf.A00(location);
            MYM mym = this.A00;
            mym.A0A.A05(c48673NGfA00, "FbNmeaCollector");
            C59522mu c59522mu = mym.A08;
            c59522mu.A00.A00("reportGeoApiInternalUse", new RunnableC73943aI(c59522mu, C18N.A0g(), Long.valueOf((c48673NGfA00 == null || c48673NGfA00.A03() == null) ? Long.MIN_VALUE : mym.A04.now() - c48673NGfA00.A03().longValue()), "FbNmeaCollector", "onLocationChanged", "FbNmeaCollector", "ContinuousSubscription", "AndroidPlatformLocationProvider"));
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
