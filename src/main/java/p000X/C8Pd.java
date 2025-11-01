package p000X;

import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Pd */
/* loaded from: classes5.dex */
public abstract class C8Pd {
    public static boolean A00;

    @NeverInline
    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (C8RY.A00().A01()) {
            C20050pB.loadLibrary("rsysvideorenderjniStaging");
        } else {
            C20050pB.loadLibrary("rsysvideorenderjniLatest");
        }
        A00 = true;
    }
}
