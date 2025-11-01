package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Chq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26682Chq {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger) {
        Boolean bool;
        int i = C1Y5.A00;
        int i2 = A00;
        if (i2 != i || (bool = A01) == null) {
            if (A01 == null || i2 != i) {
                atomicInteger.getAndIncrement();
                c1ye.A03("messaging.communitymessaging.memberactions.CommunitymessagingMemberactionsKillSwitch");
                try {
                    try {
                        A01 = true;
                        A00 = i;
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    c1ye.A01();
                }
            }
            bool = A01;
        }
        return bool.booleanValue();
    }
}
