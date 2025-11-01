package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.62e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1282662e {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.msys.thread.platypustoggle.PlatypusToggleKillSwitch");
            try {
                try {
                    C272118f.A01(100097);
                    A01 = Boolean.valueOf(C41201r9.A04());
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
