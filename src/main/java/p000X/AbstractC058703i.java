package p000X;

import android.content.Context;
import android.os.health.HealthStats;
import android.os.health.SystemHealthManager;
import android.util.Pair;

/* renamed from: X.03i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC058703i {
    public static Pair A00;

    public static Pair A00(Context context, String str) {
        HealthStats healthStats;
        Pair pair = A00;
        if (pair != null) {
            return pair;
        }
        SystemHealthManager systemHealthManager = (SystemHealthManager) context.getSystemService(SystemHealthManager.class);
        if (systemHealthManager != null) {
            try {
                HealthStats healthStatsTakeMyUidSnapshot = systemHealthManager.takeMyUidSnapshot();
                if (healthStatsTakeMyUidSnapshot != null && healthStatsTakeMyUidSnapshot.hasStats(10014) && (healthStats = healthStatsTakeMyUidSnapshot.getStats(10014).get(str)) != null) {
                    Pair pair2 = new Pair(Long.valueOf(healthStats.hasMeasurement(30005) ? healthStats.getMeasurement(30005) : 0L), Long.valueOf(healthStats.hasMeasurement(30004) ? healthStats.getMeasurement(30004) : 0L));
                    A00 = pair2;
                    return pair2;
                }
            } catch (SecurityException e) {
                AbstractC23000uN.A00().C3q("OSSysHealthCollect", e, null);
                C18960nH.A0H("lacrima", "Unable to retrieve health stats", e);
                return null;
            }
        }
        return null;
    }
}
