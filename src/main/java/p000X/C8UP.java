package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.8UP */
/* loaded from: classes5.dex */
public abstract class C8UP {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (C8RY.A00().A01()) {
            C20050pB.loadLibrary("webrtcStaging");
            C20050pB.loadLibrary("rsyscallmanagerjniStaging");
        } else {
            C20050pB.loadLibrary("webrtcLatest");
            C20050pB.loadLibrary("rsyscallmanagerjniLatest");
        }
        A00 = true;
    }
}
