package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.8On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC176818On {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (C8RY.A00().A01()) {
            C20050pB.loadLibrary("rsysmediaprocessingjniStaging");
        } else {
            C20050pB.loadLibrary("rsysmediaprocessingjniLatest");
        }
        A00 = true;
    }
}
