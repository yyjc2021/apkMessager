package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.41N, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C41N {
    public static Object A00(AnonymousClass416 anonymousClass416) throws ExecutionException, InterruptedException {
        C1ZW.A05("Must not be called on the main application thread");
        C1ZW.A00();
        if (!anonymousClass416.A0E()) {
            C5i0 c5i0 = new C5i0(null);
            Executor executor = C41O.A01;
            anonymousClass416.A03(c5i0, executor);
            anonymousClass416.A0B(c5i0, executor);
            anonymousClass416.A07(c5i0, executor);
            c5i0.A00.await();
        }
        if (anonymousClass416.A0F()) {
            return anonymousClass416.A05();
        }
        if (anonymousClass416.A05) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(anonymousClass416.A04());
    }

    public static Object A01(AnonymousClass416 anonymousClass416, TimeUnit timeUnit, long j) throws ExecutionException, TimeoutException {
        C1ZW.A05("Must not be called on the main application thread");
        C1ZW.A00();
        if (anonymousClass416 == null) {
            C1ZW.A03(anonymousClass416, "Task must not be null");
            throw C0RU.createAndThrow();
        }
        if (!anonymousClass416.A0E()) {
            C5i0 c5i0 = new C5i0(null);
            Executor executor = C41O.A01;
            anonymousClass416.A03(c5i0, executor);
            anonymousClass416.A0B(c5i0, executor);
            anonymousClass416.A07(c5i0, executor);
            if (!c5i0.A00.await(j, timeUnit)) {
                throw new TimeoutException("Timed out waiting for Task");
            }
        }
        if (anonymousClass416.A0F()) {
            return anonymousClass416.A05();
        }
        if (anonymousClass416.A05) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(anonymousClass416.A04());
    }
}
