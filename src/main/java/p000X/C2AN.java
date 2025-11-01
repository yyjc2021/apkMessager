package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2AN, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2AN {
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
            c1ye.A03("messaging.nativepagereply.core.BusinessInboxCoreKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(((C2AO) C272118f.A01(66068)).A09());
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
