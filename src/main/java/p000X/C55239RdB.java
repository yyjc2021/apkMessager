package p000X;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: X.RdB */
/* loaded from: classes10.dex */
public final class C55239RdB extends FutureTask {
    public C53985QkQ A00;

    @Override // java.util.concurrent.FutureTask
    public void done() {
        try {
            if (!isCancelled()) {
                try {
                    C53985QkQ.A00((C5NP) get(), this.A00);
                } catch (InterruptedException | ExecutionException e) {
                    C53985QkQ.A00(new C5NP(e), this.A00);
                }
            }
        } finally {
            this.A00 = null;
        }
    }
}
