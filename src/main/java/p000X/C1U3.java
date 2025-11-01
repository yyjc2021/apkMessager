package p000X;

import android.os.Looper;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.1U3 */
/* loaded from: classes2.dex */
public final class C1U3 {
    public long A00;
    public ListenableFuture A01;
    public final Executor A02;
    public final Thread A03;

    public C1U3(Executor executor) {
        C24750yX.A0G(executor, 1);
        this.A02 = executor;
        Thread thread = Looper.getMainLooper().getThread();
        C24750yX.A0C(thread);
        this.A03 = thread;
    }

    public final C1RC A00(final InterfaceC162747jI interfaceC162747jI, final ListenableFuture listenableFuture, final ListenableFuture listenableFuture2) {
        ArrayList arrayList = new ArrayList(2);
        if (listenableFuture != null) {
            arrayList.add(listenableFuture);
        }
        if (listenableFuture2 != null) {
            arrayList.add(listenableFuture2);
        }
        return C1E6.A04(arrayList).A00(new Runnable() { // from class: X.5Up
            public static final String __redex_internal_original_name = "AsyncMetadataHelper$decorateFromNullableFutures$result$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ListenableFuture listenableFuture3 = listenableFuture;
                    Object obj = listenableFuture3 != null ? listenableFuture3.get() : null;
                    ListenableFuture listenableFuture4 = listenableFuture2;
                    interfaceC162747jI.ANK(obj, listenableFuture4 != null ? listenableFuture4.get() : null);
                } catch (InterruptedException | ExecutionException unused) {
                }
            }
        }, this.A02);
    }

    public final ListenableFuture A01(final Callable callable) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this) {
            ListenableFuture listenableFuture = this.A01;
            if (listenableFuture != null && jElapsedRealtime - this.A00 < 0) {
                return listenableFuture;
            }
            final SettableFuture settableFuture = new SettableFuture();
            if (Thread.currentThread() != this.A03) {
                try {
                    settableFuture.set(callable.call());
                } catch (Throwable th) {
                    settableFuture.setException(th);
                }
            } else {
                this.A02.execute(new Runnable() { // from class: X.4pT
                    public static final String __redex_internal_original_name = "AsyncMetadataHelper$snapshot$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            settableFuture.set(callable.call());
                        } catch (Throwable th2) {
                            settableFuture.setException(th2);
                        }
                    }
                });
            }
            synchronized (this) {
                this.A00 = jElapsedRealtime;
                this.A01 = settableFuture;
            }
            return settableFuture;
        }
    }
}
