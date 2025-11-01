package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3Fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69383Fn {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.archivedchats.archive.ArchiveKillSwitch");
            try {
                try {
                    if (((C34331dm) C272118f.A01(67365)).A03(C1BN.A02(), 2)) {
                        boolean z = ((C41121qz) C272118f.A01(83029)).A02();
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    } else {
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    }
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
