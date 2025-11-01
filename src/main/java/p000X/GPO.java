package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public abstract class GPO {
    public static int A00 = -1;
    public static Boolean A01;

    public static Boolean A00(int i) {
        if (A00 != i) {
            return null;
        }
        return A01;
    }

    public static boolean A01(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = A00(i);
        return boolA00 != null ? boolA00.booleanValue() : A02(c1ye, atomicInteger, i);
    }

    public static boolean A02(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.bugreporter.threadsettings.BugreporterThreadsettingsKillSwitch");
            try {
                try {
                    A01 = true;
                    A00 = i;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
        return A01.booleanValue();
    }
}
