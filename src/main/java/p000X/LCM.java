package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public abstract class LCM {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.wellbeing.supportinclusion.proactivewarning.ProactiveWarningKillSwitch");
            try {
                try {
                    AbstractC272018e.A05(67131);
                    A01 = C18P.A0b(C1CO.A0A(AbstractC165637oT.A0G(C18P.A0H())), 36312595573249368L);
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
