package p000X;

import java.util.Iterator;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.MiT */
/* loaded from: classes9.dex */
public abstract class AbstractC47459MiT {
    public static final void A00(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        Throwable thA0r;
        Iterator it = AbstractC47552MkI.A00.iterator();
        while (it.hasNext()) {
            try {
                ((CoroutineExceptionHandler) it.next()).handleException(interfaceC09530Lf, th);
            } catch (MMI unused) {
                return;
            } catch (Throwable th2) {
                if (th == th2) {
                    thA0r = th;
                } else {
                    thA0r = C18N.A0r("Exception while trying to handle coroutine exception", th2);
                    AbstractC22810u3.A01(thA0r, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, thA0r);
            }
        }
        try {
            OKD okd = new OKD();
            okd.A00 = interfaceC09530Lf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22810u3.A01(th, okd);
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
