package p000X;

import com.facebook.msys.mci.Execution;

/* loaded from: classes11.dex */
public abstract class T81 {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsysvideoeffectjniStaging");
        } else {
            C20050pB.loadLibrary("rsysvideoeffectjniLatest");
        }
        A00 = true;
    }
}
