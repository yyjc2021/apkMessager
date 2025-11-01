package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

/* renamed from: X.2ti */
/* loaded from: classes2.dex */
public abstract class AbstractC63312ti extends AbstractRunnableC63302th {
    public static final String __redex_internal_original_name = "CombinedFuture$CombinedFutureInterruptibleTask";
    public final Executor listenerExecutor;
    public final /* synthetic */ C1RC this$0;

    public AbstractC63312ti(final C1RC this$0, Executor listenerExecutor) {
        this.this$0 = this$0;
        if (listenerExecutor != null) {
            this.listenerExecutor = listenerExecutor;
        } else {
            Preconditions.checkNotNull(listenerExecutor);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractRunnableC63302th
    public final void A04(Object result) {
        C1RC c1rc = this.this$0;
        C28161Cw c28161Cw = AbstractC63222tY.A03;
        c1rc.A00 = null;
        ((C1RE) this).this$0.set(result);
    }

    @Override // p000X.AbstractRunnableC63302th
    public final boolean A06() {
        return this.this$0.isDone();
    }
}
