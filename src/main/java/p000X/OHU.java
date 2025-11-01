package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final /* synthetic */ class OHU implements Executor {
    public /* synthetic */ C47867Mpc A00;
    public /* synthetic */ AnonymousClass415 A01;
    public /* synthetic */ NCV A02;
    public /* synthetic */ Executor A03;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.A03.execute(runnable);
        } catch (RuntimeException e) {
            if (this.A02.A00.A0E()) {
                this.A00.A00.A00.A0G(null);
                throw e;
            }
            this.A01.A01(e);
            throw e;
        }
    }
}
