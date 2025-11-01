package androidx.compose.runtime;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC56225RyY;
import p000X.C0AQ;
import p000X.C0AR;
import p000X.C0LO;
import p000X.C0LZ;
import p000X.C4D0;
import p000X.C59844Tyb;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC880948m;
import p000X.S5F;
import p000X.UA7;

/* loaded from: classes11.dex */
public final class LaunchedEffectImpl implements CoroutineExceptionHandler, UA7 {
    public static final int $stable = 8;
    public InterfaceC880948m job;
    public final InterfaceC09530Lf parentCoroutineContext;
    public final C4D0 scope;
    public final Function2 task;

    public LaunchedEffectImpl(InterfaceC09530Lf interfaceC09530Lf, Function2 function2) {
        this.parentCoroutineContext = interfaceC09530Lf;
        this.task = function2;
        this.scope = AbstractC42831uN.A02(interfaceC09530Lf.plus(interfaceC09530Lf.get(C59844Tyb.A01) != null ? this : C0AR.A00));
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        return AbstractC56225RyY.A0u(obj, this, function2);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
    }

    @Override // p000X.C0LZ
    public C0LO getKey() {
        return CoroutineExceptionHandler.Key;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) throws Throwable {
        C59844Tyb c59844Tyb = (C59844Tyb) interfaceC09530Lf.get(C59844Tyb.A01);
        if (c59844Tyb != null) {
            c59844Tyb.AAU(this, th);
        }
        CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) this.parentCoroutineContext.get(CoroutineExceptionHandler.Key);
        if (coroutineExceptionHandler == null) {
            throw th;
        }
        coroutineExceptionHandler.handleException(interfaceC09530Lf, th);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return C0AQ.A01(this, c0lo);
    }

    @Override // p000X.UA7
    public void onAbandoned() {
        InterfaceC880948m interfaceC880948m = this.job;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(new S5F());
        }
        this.job = null;
    }

    @Override // p000X.UA7
    public void onForgotten() {
        InterfaceC880948m interfaceC880948m = this.job;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(new S5F());
        }
        this.job = null;
    }

    @Override // p000X.UA7
    public void onRemembered() {
        InterfaceC880948m interfaceC880948m = this.job;
        if (interfaceC880948m != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            interfaceC880948m.ADv(cancellationException);
        }
        this.job = AbstractC42681u7.A02(null, null, this.task, this.scope, 3);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return C0AQ.A02(this, interfaceC09530Lf);
    }
}
