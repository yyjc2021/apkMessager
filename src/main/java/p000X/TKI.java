package p000X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public abstract class TKI {
    public static final Throwable A00 = new C59890TzN();

    public static boolean A00(Throwable th, AtomicReference atomicReference) {
        Object obj;
        do {
            obj = atomicReference.get();
            if (obj == A00) {
                return false;
            }
        } while (!C1GT.A00(atomicReference, obj, obj == null ? th : new OKR(Arrays.asList((Throwable) obj, th))));
        return true;
    }
}
