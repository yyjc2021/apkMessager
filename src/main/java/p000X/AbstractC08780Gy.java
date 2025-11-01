package p000X;

import com.facebook.profilo.provider.systemcounters.SystemCounterThread;

/* renamed from: X.0Gy */
/* loaded from: classes.dex */
public abstract class AbstractC08780Gy {
    static {
        C20050pB.loadLibrary("profilo_systemcounters");
    }

    public static void A00(int i) {
        SystemCounterThread.nativeAddToWhitelist(i);
    }
}
