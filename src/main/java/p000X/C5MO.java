package p000X;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: X.5MO */
/* loaded from: classes4.dex */
public final class C5MO extends FutureTask {
    public C5MN A00;

    @Override // java.util.concurrent.FutureTask
    public void done() {
        try {
            if (!isCancelled()) {
                try {
                    C5MN.A00((C5NP) get(), this.A00);
                } catch (InterruptedException | ExecutionException e) {
                    C5MN.A00(new C5NP(e), this.A00);
                }
            }
        } finally {
            this.A00 = null;
        }
    }
}
