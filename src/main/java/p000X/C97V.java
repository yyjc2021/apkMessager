package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.97V, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C97V {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.nativepagereply.orders.BiiMOrdersKillSwitch");
            try {
                try {
                    C272118f.A01(66068);
                    A01 = Boolean.valueOf(C2AO.A01());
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
