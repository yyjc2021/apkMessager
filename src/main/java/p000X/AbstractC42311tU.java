package p000X;

import android.os.Looper;

/* renamed from: X.1tU */
/* loaded from: classes2.dex */
public abstract class AbstractC42311tU {
    public static final long A00;

    static {
        Object c0ak;
        try {
            c0ak = Long.valueOf(Looper.getMainLooper().getThread().getId());
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        if (c0ak instanceof C0AK) {
            c0ak = -1L;
        }
        A00 = ((Number) c0ak).longValue();
    }

    public static final void A00() {
        if (!AnonymousClass050.isEndToEndTestRun && !A01()) {
            throw C18O.A0W("This must run on the main thread; but is running on ", Thread.currentThread().getName());
        }
    }

    public static final boolean A01() {
        return A00 == Thread.currentThread().getId();
    }
}
