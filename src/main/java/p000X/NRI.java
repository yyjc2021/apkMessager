package p000X;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* loaded from: classes9.dex */
public final class NRI implements LocationListener {
    public OXI A00;
    public Location A01;

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (AbstractC47440MiA.A00(location, this.A01)) {
            this.A01 = location;
        }
        OXI oxi = this.A00;
        if (oxi != null) {
            oxi.onSuccess(C47869Mpe.A00(this.A01));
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
