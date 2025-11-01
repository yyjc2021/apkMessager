package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.82s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1722682s {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.integrity.threadwarnings.core.ReportedUserKillSwitch");
            try {
                try {
                    C272118f.A01(67132);
                    C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                    A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313372962528365L));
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
