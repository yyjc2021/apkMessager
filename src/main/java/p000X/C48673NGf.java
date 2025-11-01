package p000X;

import android.location.Location;
import com.google.common.base.Preconditions;

/* renamed from: X.NGf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48673NGf {
    public final Location A00;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C48673NGf(Location location) {
        boolean z;
        if (location.getLatitude() == 0.0d) {
            z = location.getLongitude() != 0.0d;
        }
        Preconditions.checkArgument(z, "location must have latitude/longitude");
        this.A00 = location;
    }

    public static C48673NGf A00(Location location) {
        if (!AbstractC47172Mdc.A00(location)) {
            return null;
        }
        Preconditions.checkNotNull(location);
        return new C48673NGf(new Location(location));
    }

    public Double A01() {
        Location location = this.A00;
        if (location.hasAltitude()) {
            return Double.valueOf(location.getAltitude());
        }
        return null;
    }

    public Float A02() {
        Location location = this.A00;
        if (location.hasAccuracy()) {
            return Float.valueOf(location.getAccuracy());
        }
        return null;
    }

    public Long A03() {
        long time = this.A00.getTime();
        if (time == 0) {
            return null;
        }
        return Long.valueOf(time);
    }

    public String toString() {
        return this.A00.toString();
    }
}
