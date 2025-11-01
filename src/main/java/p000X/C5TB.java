package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5TB, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5TB {
    public static int A00 = -1;
    public static Boolean A01;

    public static Boolean A00(int i) {
        if (A00 != i) {
            return null;
        }
        return A01;
    }

    public static boolean A01(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.aibot.core.AiBotKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(((C34781ei) C272118f.A01(67762)).A0x());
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
