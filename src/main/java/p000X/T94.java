package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public abstract class T94 {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("payments.p2p.messenger.threadsettingsactionbutton.ThreadSettingsPaymentsActionButtonKillSwitch");
            try {
                try {
                    A01 = C18P.A0b((InterfaceC88924Cq) C273418w.A0D(((C182898j8) AbstractC272018e.A05(68409)).A00), 36312651411363196L);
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
