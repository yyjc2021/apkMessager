package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* renamed from: X.4CC, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4CC extends FutureTask implements ListenableFuture {
    public C36121hC A00;
    public C36121hC A01;
    public boolean A02;

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        synchronized (this) {
            if (this.A02) {
                try {
                    executor.execute(runnable);
                    return;
                } catch (RuntimeException e) {
                    C117015ee.A00("Combined executeListener", null, e);
                    return;
                }
            }
            C36121hC c36121hC = new C36121hC(runnable, executor);
            C36121hC c36121hC2 = this.A00;
            if (c36121hC2 != null) {
                c36121hC2.A00 = c36121hC;
                this.A00 = c36121hC;
            } else {
                if (this.A01 != null) {
                    Preconditions.checkState(false);
                    throw C0RU.createAndThrow();
                }
                this.A00 = c36121hC;
                this.A01 = c36121hC;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        synchronized (this) {
            boolean z = !this.A02;
            if (z) {
                this.A02 = true;
                C36121hC c36121hC = this.A01;
                if (c36121hC != null) {
                    this.A01 = null;
                    this.A00 = null;
                    do {
                        try {
                            c36121hC.A02.execute(c36121hC.A01);
                        } catch (RuntimeException e) {
                            C117015ee.A00("Combined executeListener", null, e);
                        }
                        c36121hC = c36121hC.A00;
                    } while (c36121hC != null);
                    return;
                }
                if (this.A00 == null) {
                    return;
                } else {
                    Preconditions.checkState(false);
                }
            } else {
                Preconditions.checkState(z);
            }
            throw C0RU.createAndThrow();
        }
    }
}
