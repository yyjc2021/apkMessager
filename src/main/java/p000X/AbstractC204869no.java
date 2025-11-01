package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.9no, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204869no {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.avatar.avatartab.AvatarAvatartabKillSwitch");
            try {
                try {
                    A01 = C18P.A0b(C1CO.A08(), 36317483247350356L);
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
