package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.S0c */
/* loaded from: classes11.dex */
public abstract class AbstractC56310S0c {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsyscowatchjniStaging");
        } else {
            C20050pB.loadLibrary("rsyscowatchjniLatest");
        }
        A00 = true;
    }
}
