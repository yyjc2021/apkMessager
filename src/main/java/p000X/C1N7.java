package p000X;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: X.1N7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1N7 implements C44Z {
    public Throwable A00;
    public boolean A01;

    public synchronized void A00() {
        this.A01 = true;
    }

    public void A01(Future future) throws ExecutionException, InterruptedException {
        if (!future.isDone() || future.isCancelled()) {
            return;
        }
        try {
            future.get();
        } catch (ExecutionException e) {
            if (e.getCause() != null) {
                synchronized (this) {
                    this.A00 = e.getCause();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // p000X.C44Z
    public void targetDestructed() {
        Throwable th;
        synchronized (this) {
            if (!this.A01 && (th = this.A00) != null) {
                throw new C74393b5("Scheduled Executor Swallowed Crash", th);
            }
        }
    }
}
