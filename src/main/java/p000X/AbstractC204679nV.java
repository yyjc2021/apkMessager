package p000X;

import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9nV */
/* loaded from: classes5.dex */
public abstract class AbstractC204679nV {
    public static boolean A00;

    @NeverInline
    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsyspollsjniStaging");
        } else {
            C20050pB.loadLibrary("rsyspollsjniLatest");
        }
        A00 = true;
    }
}
