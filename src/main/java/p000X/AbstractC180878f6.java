package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC180878f6 {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.media.ephemeralmedia.core.EphemeralMediaCoreKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(((C180888f7) C272118f.A01(67989)).A00());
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
