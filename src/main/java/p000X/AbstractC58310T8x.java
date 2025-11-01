package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.T8x, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58310T8x {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.publicchats.blockandbanuser.PublicchatsBlockandbanuserKillSwitch");
            try {
                try {
                    A01 = C18P.A0b(C1CO.A08(), 36318990779628310L);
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
