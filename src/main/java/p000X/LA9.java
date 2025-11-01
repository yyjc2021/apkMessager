package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class LA9 implements C4AA {
    public final /* synthetic */ C4AA A00;
    public final /* synthetic */ LA8 A01;
    public final /* synthetic */ C125175ur A02;

    public LA9(final C4AA this$0, final LA8 val$taskExecutor, final C125175ur val$callable) {
        this.A01 = val$taskExecutor;
        this.A00 = this$0;
        this.A02 = val$callable;
    }

    @Override // p000X.C4AA
    public ListenableFuture ADF() {
        return !this.A01.compareAndSet(LB2.NOT_RUN, LB2.STARTED) ? C1E6.A06() : this.A00.ADF();
    }

    public String toString() {
        return this.A00.toString();
    }
}
