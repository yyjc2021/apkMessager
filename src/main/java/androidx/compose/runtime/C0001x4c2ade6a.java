package androidx.compose.runtime;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C27r;
import p000X.C59844Tyb;
import p000X.C59877Tz9;
import p000X.InterfaceC09530Lf;

/* renamed from: androidx.compose.runtime.RememberedCoroutineScope$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes11.dex */
public final class C0001x4c2ade6a extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C59844Tyb $traceContext$inlined;
    public final /* synthetic */ C59877Tz9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0001x4c2ade6a(C27r c27r, C59844Tyb c59844Tyb, C59877Tz9 c59877Tz9) {
        super(c27r);
        this.$traceContext$inlined = c59844Tyb;
        this.this$0 = c59877Tz9;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) throws Throwable {
        this.$traceContext$inlined.AAU(this.this$0, th);
        InterfaceC09530Lf interfaceC09530Lf2 = this.this$0.A01;
        C27r c27r = CoroutineExceptionHandler.Key;
        CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) interfaceC09530Lf2.get(c27r);
        if (coroutineExceptionHandler == null && (coroutineExceptionHandler = (CoroutineExceptionHandler) this.this$0.A02.get(c27r)) == null) {
            throw th;
        }
        coroutineExceptionHandler.handleException(interfaceC09530Lf, th);
    }
}
