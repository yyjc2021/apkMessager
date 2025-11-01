package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.7WX, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7WX {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.encryptedbackups.onetimecode.generateflow.notification.EncryptedbackupsOnetimecodeGenerateflowNotificationKillSwitch");
            try {
                try {
                    A01 = C18P.A0b(C1CO.A08(), 2342158735823087617L);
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
