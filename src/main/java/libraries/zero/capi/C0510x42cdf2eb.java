package libraries.zero.capi;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.AnonymousClass001;
import p000X.C27r;
import p000X.CQJ;
import p000X.InterfaceC09530Lf;

/* renamed from: libraries.zero.capi.ZeroNetworkDetection$createExceptionHandler$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0510x42cdf2eb extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ String $category$inlined;
    public final /* synthetic */ CQJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0510x42cdf2eb(C27r c27r, CQJ cqj, String str) {
        super(c27r);
        this.this$0 = cqj;
        this.$category$inlined = str;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        throw AnonymousClass001.A0R("handleException");
    }
}
