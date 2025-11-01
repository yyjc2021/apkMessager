package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.Tzj */
/* loaded from: classes11.dex */
public final class RunnableC59910Tzj extends AtomicReferenceArray implements Runnable, Callable, InterfaceC60122U8z {
    public static final String __redex_internal_original_name = "ScheduledRunnable";
    public static final long serialVersionUID = -6120223772001106981L;
    public Runnable actual;
    public static final Object A02 = AnonymousClass001.A0S();
    public static final Object A03 = AnonymousClass001.A0S();
    public static final Object A00 = AnonymousClass001.A0S();
    public static final Object A01 = AnonymousClass001.A0S();

    public void A00(Future future) {
        Object obj;
        do {
            boolean z = true;
            obj = get(1);
            if (obj != A01) {
                if (obj == A03) {
                    z = false;
                } else if (obj != A00) {
                }
                future.cancel(z);
                return;
            }
            return;
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = A01;
            if (obj6 == obj || obj6 == (obj4 = A03) || obj6 == (obj5 = A00)) {
                break;
            }
            boolean z = false;
            if (get(2) != Thread.currentThread()) {
                z = true;
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 != null) {
                    ((Future) obj6).cancel(z);
                }
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = A02) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((UA2) obj2).ANW(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zCompareAndSet;
        Object obj4;
        Object obj5;
        lazySet(2, Thread.currentThread());
        try {
            this.actual.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != A02) {
                    ((UA2) obj4).ANW(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 != A03) {
                        return;
                    } else {
                        return;
                    }
                } while (!compareAndSet(1, obj5, A01));
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        obj4 = get(0);
        if (obj4 != A02 && compareAndSet(0, obj4, A01) && obj4 != null) {
            ((UA2) obj4).ANW(this);
        }
        do {
            obj5 = get(1);
            if (obj5 != A03 || obj5 == A00) {
                return;
            }
        } while (!compareAndSet(1, obj5, A01));
    }
}
