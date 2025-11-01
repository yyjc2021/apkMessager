package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.8f0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180828f0 implements InterfaceC75783dc {
    public final InterfaceC75783dc A00;
    public final Executor A01;

    public C180828f0(InterfaceC75783dc interfaceC75783dc, Executor executor) {
        C24750yX.A0G(executor, 1);
        this.A01 = executor;
        this.A00 = interfaceC75783dc;
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(final ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        final SettableFuture settableFuture = new SettableFuture();
        this.A01.execute(new Runnable(this) { // from class: X.8kL
            public static final String __redex_internal_original_name = "FetchStrategyUseExecutor$fetch$1";
            public final /* synthetic */ C180828f0 A00;

            {
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                settableFuture.setFuture(this.A00.A00.ATJ(immutableList));
            }
        });
        return settableFuture;
    }
}
