package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Mkp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47585Mkp {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.threadsubscriptions.plugin.threadsettings.ThreadSettingsKillSwitch");
            try {
                try {
                    AbstractC272018e.A05(148038);
                    A01 = C18P.A0b(C1CO.A0A(C1BN.A02()), 36322753170787682L);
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
