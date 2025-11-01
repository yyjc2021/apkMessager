package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class QIN {
    public static boolean A02;
    public int A00;
    public C53786QbC A01;

    public static void A00(QIN qin) {
        if (qin.A01.A09() || A02) {
            return;
        }
        A02 = true;
        Thread threadCurrentThread = Thread.currentThread();
        AbstractC54007Qlg.A02("BlockState", AbstractC10760Rg.A0x("Cannot use BlockState from non-optic thread. Current thread: ", threadCurrentThread.getName(), " Stack trace: ", Arrays.toString(threadCurrentThread.getStackTrace())));
    }
}
