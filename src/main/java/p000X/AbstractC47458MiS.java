package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.MiS, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47458MiS {
    @NeverInline
    public static final void A00(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) interfaceC09530Lf.get(CoroutineExceptionHandler.Key);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(interfaceC09530Lf, th);
                return;
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeExceptionA0r = C18N.A0r("Exception while trying to handle coroutine exception", th2);
                AbstractC22810u3.A01(runtimeExceptionA0r, th);
                th = runtimeExceptionA0r;
            }
        }
        AbstractC47459MiT.A00(interfaceC09530Lf, th);
    }
}
