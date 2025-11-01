package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.QBi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53303QBi {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsysrealtimesessionjniStaging");
        } else {
            C20050pB.loadLibrary("rsysrealtimesessionjniLatest");
        }
        A00 = true;
    }
}
