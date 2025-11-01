package p000X;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Old, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51178Old implements Function2 {
    public final /* synthetic */ InterfaceC880948m A00;

    public C51178Old(InterfaceC880948m interfaceC880948m) {
        this.A00 = interfaceC880948m;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        InterfaceC880948m interfaceC880948m = this.A00;
        CancellationException cancellationException = null;
        if (th != null && (!(th instanceof CancellationException) || (cancellationException = (CancellationException) th) == null)) {
            cancellationException = new CancellationException("CompletableFuture was completed exceptionally");
            cancellationException.initCause(th);
        }
        interfaceC880948m.ADv(cancellationException);
        return C0Es.A00;
    }
}
