package p000X;

import com.facebook.msys.mci.Execution;

/* renamed from: X.Mj3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47494Mj3 {
    public static boolean A00;

    public static void A00() {
        if (A00) {
            return;
        }
        Execution.initialize();
        C20050pB.loadLibrary("jniperflogger");
        C20050pB.loadLibrary("rtcdgwserviceholderjni");
        A00 = true;
    }
}
