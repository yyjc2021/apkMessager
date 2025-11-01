package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.MkY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47568MkY {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.business.ads.leadgen.messenger.BusinessAdsLeadgenMessengerKillSwitch");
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
        return A01.booleanValue();
    }
}
