package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.8Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC176948Pw {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        C20050pB.loadLibrary("rsysendedjni");
        A00 = true;
    }
}
