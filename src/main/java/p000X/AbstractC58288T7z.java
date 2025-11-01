package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.T7z */
/* loaded from: classes11.dex */
public abstract class AbstractC58288T7z {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsysnetobjectjniStaging");
        } else {
            C20050pB.loadLibrary("rsysnetobjectjniLatest");
        }
        A00 = true;
    }
}
