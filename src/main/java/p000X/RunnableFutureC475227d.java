package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* renamed from: X.27d */
/* loaded from: classes2.dex */
public final class RunnableFutureC475227d extends AbstractC89694Gi implements RunnableFuture {
    public volatile AbstractRunnableC63302th A00;

    @NeverInline
    public RunnableFutureC475227d(final Callable callable) {
        this.A00 = new AbstractRunnableC63302th(callable) { // from class: X.3yJ
            public static final String __redex_internal_original_name = "TrustedListenableFutureTask$TrustedFutureInterruptibleTask";
            public final Callable callable;

            {
                if (callable != null) {
                    this.callable = callable;
                } else {
                    Preconditions.checkNotNull(callable);
                    throw C0RU.createAndThrow();
                }
            }

            @Override // p000X.AbstractRunnableC63302th
            public Object A01() {
                return this.callable.call();
            }

            @Override // p000X.AbstractRunnableC63302th
            public String A02() {
                return this.callable.toString();
            }

            @Override // p000X.AbstractRunnableC63302th
            public void A04(Object result) {
                this.this$0.set(result);
            }

            @Override // p000X.AbstractRunnableC63302th
            public void A05(Throwable error) {
                this.this$0.setException(error);
            }

            @Override // p000X.AbstractRunnableC63302th
            public final boolean A06() {
                return this.this$0.isDone();
            }
        };
    }

    @Override // p000X.AbstractC62992t9
    public void afterDone() {
        AbstractRunnableC63302th abstractRunnableC63302th;
        if (wasInterrupted() && (abstractRunnableC63302th = this.A00) != null) {
            abstractRunnableC63302th.A03();
        }
        this.A00 = null;
    }

    @Override // p000X.AbstractC62992t9
    public String pendingToString() {
        AbstractRunnableC63302th abstractRunnableC63302th = this.A00;
        if (abstractRunnableC63302th == null) {
            return super.pendingToString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("task=[");
        sbA0k.append(abstractRunnableC63302th);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        AbstractRunnableC63302th abstractRunnableC63302th = this.A00;
        if (abstractRunnableC63302th != null) {
            abstractRunnableC63302th.run();
        }
        this.A00 = null;
    }
}
