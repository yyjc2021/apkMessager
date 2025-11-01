package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.8PR */
/* loaded from: classes5.dex */
public abstract class C8PR {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (C8RY.A00().A01()) {
            C20050pB.loadLibrary("rsysscreensharejniStaging");
        } else {
            C20050pB.loadLibrary("rsysscreensharejniLatest");
        }
        A00 = true;
    }
}
