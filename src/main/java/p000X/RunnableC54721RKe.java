package p000X;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.RKe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class RunnableC54721RKe implements Runnable {
    public static final String __redex_internal_original_name = "zzt";
    public /* synthetic */ C53893Qi9 A00;
    public /* synthetic */ Runnable A01;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C53893Qi9 c53893Qi9 = this.A00;
        AtomicReference atomicReference = c53893Qi9.A01;
        if (atomicReference.getAndSet(Thread.currentThread()) != null) {
            throw AbstractC50863Ofy.A0g();
        }
        try {
            this.A01.run();
            atomicReference.set(null);
            C53893Qi9.A00(c53893Qi9);
        } catch (Throwable th) {
            try {
                atomicReference.set(null);
                C53893Qi9.A00(c53893Qi9);
                throw th;
            } finally {
            }
        }
    }
}
