package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.8PA, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8PA {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (C8RY.A00().A01()) {
            C20050pB.loadLibrary("rsyswearabledevicestatejniStaging");
        } else {
            C20050pB.loadLibrary("rsyswearabledevicestatejniLatest");
        }
        A00 = true;
    }
}
