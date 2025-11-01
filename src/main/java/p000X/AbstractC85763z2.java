package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* renamed from: X.3z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85763z2 {
    public static Object A00(Future future) {
        try {
            return future.get();
        } catch (InterruptedException e) {
            e = e;
            AnonymousClass001.A16();
            C18960nH.A05(future.getClass(), "Exception while blocking for future result", e);
            return null;
        } catch (CancellationException | ExecutionException e2) {
            e = e2;
            C18960nH.A05(future.getClass(), "Exception while blocking for future result", e);
            return null;
        }
    }

    public static void A01(final C4LW c4lw, final ListenableFuture listenableFuture, Executor executor) {
        listenableFuture.addListener(new Runnable() { // from class: X.3z3
            public static final String __redex_internal_original_name = "FutureUtils$1";

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                try {
                    c4lw.onSuccess(C1FZ.A00(listenableFuture));
                } catch (RuntimeException e) {
                    c4lw.onFailure(e);
                } catch (ExecutionException e2) {
                    if (e2.getCause() instanceof Error) {
                        throw e2.getCause();
                    }
                    c4lw.onFailure(e2.getCause());
                }
            }
        }, executor);
    }

    public static boolean A02(Future future) {
        return (future == null || future.isDone()) ? false : true;
    }
}
