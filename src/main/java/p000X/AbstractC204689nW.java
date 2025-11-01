package p000X;

import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204689nW {
    public static boolean A00;

    @NeverInline
    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsysstreamjniStaging");
        } else {
            C20050pB.loadLibrary("rsysstreamjniLatest");
        }
        A00 = true;
    }
}
