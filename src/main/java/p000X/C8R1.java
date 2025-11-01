package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.8R1, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8R1 {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        C20050pB.loadLibrary("rschatdtransportsenderapisjni");
        A00 = true;
    }
}
