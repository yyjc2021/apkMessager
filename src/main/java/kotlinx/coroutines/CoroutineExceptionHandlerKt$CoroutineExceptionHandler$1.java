package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* loaded from: classes8.dex */
public final class CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Function2 $handler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1(Function2 function2, C27r c27r) {
        super(c27r);
        this.$handler = function2;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.$handler.invoke(interfaceC09530Lf, th);
    }
}
