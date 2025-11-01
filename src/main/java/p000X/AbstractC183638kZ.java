package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC183638kZ {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.translation.TranslationKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(((C1280261g) AbstractC272018e.A05(68561)).A01());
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
