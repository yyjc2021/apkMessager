package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.NBg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48590NBg {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger) {
        Boolean bool;
        int i = C1Y5.A00;
        return (A00 != i || (bool = A01) == null) ? A01(c1ye, atomicInteger, i) : bool.booleanValue();
    }

    public static boolean A01(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.search.messages.core.MessageSearchCoreKillSwitch");
            try {
                try {
                    A01 = C18P.A0b(C1CO.A08(), 2342157047895892021L);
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
