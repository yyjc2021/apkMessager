package p000X;

import com.facebook.msys.mci.Execution;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Pc */
/* loaded from: classes5.dex */
public abstract class AbstractC176858Pc {
    public static boolean A00;

    @NeverInline
    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        C20050pB.loadLibrary("rsysvideosubscriptionsjni");
        A00 = true;
    }
}
