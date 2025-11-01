package p000X;

import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.T7q, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58279T7q {
    public static boolean A00;

    @NeverInline
    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsyscallmanagercallintentcommonjniStaging");
        } else {
            C20050pB.loadLibrary("rsyscallmanagercallintentcommonjniLatest");
        }
        A00 = true;
    }
}
