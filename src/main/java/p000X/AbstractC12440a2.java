package p000X;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* renamed from: X.0a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12440a2 {
    public static void A02(LocationListener locationListener, LocationManager locationManager, String str, long j) {
        C0ET.A00();
        locationManager.requestLocationUpdates(str, j, 0.0f, locationListener);
    }

    public static Location A00(LocationManager locationManager, String str) {
        C0ET.A00();
        return locationManager.getLastKnownLocation(str);
    }

    public static void A01(LocationListener locationListener, LocationManager locationManager) {
        C0ET.A00();
        locationManager.removeUpdates(locationListener);
    }
}
