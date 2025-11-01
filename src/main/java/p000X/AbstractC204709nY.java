package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.9nY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204709nY {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        if (AbstractC165647oU.A1L()) {
            C20050pB.loadLibrary("rsysapivideoinputjniStaging");
        } else {
            C20050pB.loadLibrary("rsysapivideoinputjniLatest");
        }
        A00 = true;
    }
}
