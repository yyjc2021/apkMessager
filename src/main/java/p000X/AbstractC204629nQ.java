package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.9nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204629nQ {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        C20050pB.loadLibrary("rsysaudioframejni");
        A00 = true;
    }
}
