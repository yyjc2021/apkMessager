package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.27f */
/* loaded from: classes2.dex */
public final class C475427f extends AbstractRunnableC63302th {
    public static final String __redex_internal_original_name = "TrustedListenableFutureTask$TrustedFutureInterruptibleAsyncTask";
    public final C4AA callable;
    public final /* synthetic */ RunnableFutureC475227d this$0;

    public C475427f(final C4AA this$0, RunnableFutureC475227d callable) {
        this.this$0 = callable;
        this.callable = this$0;
    }

    @Override // p000X.AbstractRunnableC63302th
    public /* bridge */ /* synthetic */ Object A01() {
        ListenableFuture listenableFutureADF = this.callable.ADF();
        C4AA c4aa = this.callable;
        if (listenableFutureADF != null) {
            return listenableFutureADF;
        }
        Preconditions.checkNotNull(listenableFutureADF, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", c4aa);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractRunnableC63302th
    public /* bridge */ /* synthetic */ void A04(Object result) {
        this.this$0.setFuture((ListenableFuture) result);
    }

    @Override // p000X.AbstractRunnableC63302th
    public final boolean A06() {
        return this.this$0.isDone();
    }
}
