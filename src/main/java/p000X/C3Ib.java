package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Ib, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Ib {
    public static C3Ib A06;
    public C48c A00;
    public FbSharedPreferences A01;
    public C28051Cd A02;
    public C28051Cd A03;
    public Map A04;
    public ScheduledExecutorService A05;

    public static synchronized C3Ib A00(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd, C28051Cd c28051Cd2) {
        C3Ib c3Ib;
        c3Ib = A06;
        if (c3Ib == null) {
            c3Ib = new C3Ib();
            c3Ib.A04 = new ConcurrentHashMap();
            c3Ib.A05 = Executors.newSingleThreadScheduledExecutor();
            c3Ib.A01 = fbSharedPreferences;
            c3Ib.A00 = fbSharedPreferences.edit();
            c3Ib.A03 = c28051Cd;
            c3Ib.A02 = c28051Cd2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            FbSharedPreferences fbSharedPreferences2 = c3Ib.A01;
            long jA06 = C18O.A06(fbSharedPreferences2, c28051Cd2);
            if (jCurrentTimeMillis < jA06) {
                C28051Cd c28051Cd3 = c3Ib.A03;
                C24750yX.A0G(c28051Cd3, 1);
                String strBGH = ((C19F) fbSharedPreferences2).BGH(c28051Cd3);
                if (strBGH != null) {
                    c3Ib.A04.put(String.valueOf(c28051Cd3), strBGH);
                    c3Ib.A05.schedule(new C3XH(c3Ib), (jA06 - jCurrentTimeMillis) / 1000, TimeUnit.SECONDS);
                }
            } else {
                C48c c48c = c3Ib.A00;
                c48c.Co4(c3Ib.A03);
                c48c.Co4(c28051Cd2);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A06 = c3Ib;
        }
        return c3Ib;
    }
}
