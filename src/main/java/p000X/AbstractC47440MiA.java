package p000X;

import android.location.Location;

/* renamed from: X.MiA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47440MiA {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (r1 >= 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Location location, Location location2) {
        boolean z;
        if (location2 != null) {
            long time = location.getTime() - location2.getTime();
            boolean zA1T = C18O.A1T((time > 120000L ? 1 : (time == 120000L ? 0 : -1)));
            boolean zA1S = AbstractC93754aD.A1S((time > (-120000L) ? 1 : (time == (-120000L) ? 0 : -1)));
            boolean zA1T2 = C18O.A1T((time > 0L ? 1 : (time == 0L ? 0 : -1)));
            if (!zA1T) {
                if (!zA1S) {
                    int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
                    boolean z2 = true;
                    if (accuracy <= 0) {
                        z2 = false;
                        z = true;
                    }
                    z = false;
                    boolean z3 = accuracy > 200;
                    String provider = location.getProvider();
                    String provider2 = location2.getProvider();
                    boolean zA1T3 = provider == null ? AnonymousClass001.A1T(provider2) : provider.equals(provider2);
                    if (z || (zA1T2 && (!z2 || (!z3 && zA1T3)))) {
                    }
                }
                return false;
            }
        }
        return true;
    }
}
