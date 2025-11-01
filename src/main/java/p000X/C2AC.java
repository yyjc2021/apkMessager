package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.2AC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2AC extends C2AA {
    public static final String __redex_internal_original_name = "AbstractTransformFuture$AsyncTransformFuture";

    @Override // p000X.C2AA
    public /* bridge */ /* synthetic */ Object A03(Object function, Object input) {
        InterfaceC878647k interfaceC878647k = (InterfaceC878647k) function;
        ListenableFuture listenableFutureA8o = interfaceC878647k.A8o(input);
        if (listenableFutureA8o != null) {
            return listenableFutureA8o;
        }
        Preconditions.checkNotNull(listenableFutureA8o, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC878647k);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C2AA
    public /* bridge */ /* synthetic */ void A04(Object result) {
        setFuture((ListenableFuture) result);
    }
}
