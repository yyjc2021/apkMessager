package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.5hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC118495hp {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        C20050pB.loadLibrary("rsystransportjni");
        A00 = true;
    }
}
