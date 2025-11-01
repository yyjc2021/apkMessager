package p000X;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.12P, reason: invalid class name */
/* loaded from: classes.dex */
public class C12P extends C12L implements Runnable, C12O {
    public static final String __redex_internal_original_name = "ListenableScheduledFutureImpl";
    public final C12T A00;

    @Override // p000X.C12J
    public /* bridge */ /* synthetic */ Object A00() {
        return this.A00;
    }

    @Override // p000X.C12K
    public /* bridge */ /* synthetic */ C12T A01() {
        return this.A00;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.run();
    }

    public C12P(Handler handler, Object obj, Runnable runnable) {
        super.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C12T c12t = new C12T(runnable, obj);
        c12t.A00 = new C12G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c12t;
    }

    @Override // p000X.C12N
    public void addListener(Runnable runnable, Executor executor) {
        throw C0RU.createAndThrow();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    public C12P(Handler handler, Callable callable) {
        super.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C12T c12t = new C12T(callable);
        c12t.A00 = new C12G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c12t;
    }
}
