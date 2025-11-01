package p000X;

import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204639nR {
    public static boolean A00;

    @NeverInline
    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsdevxcallagentjniStaging");
        } else {
            C20050pB.loadLibrary("rsdevxcallagentjniLatest");
        }
        A00 = true;
    }
}
