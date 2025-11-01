package p000X;

import android.content.Context;
import android.os.PowerManager;

/* renamed from: X.N6r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48474N6r {
    public static final String A00;

    static {
        String strA00 = C101804pE.A00("WakeLocks");
        C24750yX.A0C(strA00);
        A00 = strA00;
    }

    public static final PowerManager.WakeLock A00(Context context, String str) {
        boolean zA0V = C24750yX.A0V(context, str);
        Object systemService = context.getApplicationContext().getSystemService("power");
        C24750yX.A0K(systemService, C18M.A00(1918));
        String strA0Z = AbstractC10760Rg.A0Z("WorkManager: ", str);
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(zA0V ? 1 : 0, strA0Z);
        C0HQ.A02(wakeLockNewWakeLock, strA0Z);
        synchronized (NBS.A00) {
            NBS.A01.put(wakeLockNewWakeLock, strA0Z);
        }
        C24750yX.A0C(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
