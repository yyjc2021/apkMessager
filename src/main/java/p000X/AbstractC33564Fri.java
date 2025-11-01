package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Fri, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33564Fri {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.archivedchats.archivedchats.ArchivedChatsKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(((C34331dm) C272118f.A01(67365)).A03(C1BN.A06(C18Q.A09()), 2));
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
