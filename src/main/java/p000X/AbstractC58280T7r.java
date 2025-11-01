package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.T7r, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58280T7r {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsyscoexcallcontextjniStaging");
        } else {
            C20050pB.loadLibrary("rsyscoexcallcontextjniLatest");
        }
        A00 = true;
    }
}
