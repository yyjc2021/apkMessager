package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.1RE */
/* loaded from: classes2.dex */
public final class C1RE extends AbstractC63312ti {
    public static final String __redex_internal_original_name = "CombinedFuture$CallableInterruptibleTask";
    public final Callable callable;
    public final /* synthetic */ C1RC this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1RE(final C1RC this$0, Callable callable, Executor listenerExecutor) {
        super(this$0, listenerExecutor);
        this.this$0 = this$0;
        this.callable = callable;
    }

    @Override // p000X.AbstractRunnableC63302th
    public Object A01() {
        return this.callable.call();
    }
}
