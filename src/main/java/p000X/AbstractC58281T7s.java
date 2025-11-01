package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.T7s */
/* loaded from: classes11.dex */
public abstract class AbstractC58281T7s {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsyscountdowntimerjniStaging");
        } else {
            C20050pB.loadLibrary("rsyscountdowntimerjniLatest");
        }
        A00 = true;
    }
}
