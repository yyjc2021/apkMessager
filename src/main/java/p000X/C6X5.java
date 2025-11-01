package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6X5, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6X5 {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.powerupsavatar.common.CommonAvatarPowerUpKillSwitch");
            try {
                try {
                    AbstractC272018e.A05(68572);
                    A01 = Boolean.valueOf(C6X6.A00());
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
