package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* renamed from: X.Dim */
/* loaded from: classes6.dex */
public final class CallableC28911Dim implements Callable {
    public final Object A00;
    public final /* synthetic */ C27556CxS A01;

    public CallableC28911Dim(C27556CxS c27556CxS, Object obj) {
        this.A01 = c27556CxS;
        this.A00 = obj;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C27556CxS c27556CxS = this.A01;
        InterfaceC30112E8y interfaceC30112E8y = c27556CxS.A02;
        Object obj = this.A00;
        ListenableFuture listenableFutureDCL = interfaceC30112E8y.DCL(obj);
        C1E6.A0C(c27556CxS.A01, new C28517Dc7(c27556CxS, obj), listenableFutureDCL);
        return listenableFutureDCL;
    }
}
