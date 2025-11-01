package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.97U, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C97U {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.livelocation.core.LiveLocationKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(((C180438e7) AbstractC272018e.A05(66090)).A00());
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
