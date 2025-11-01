package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: X.5MN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5MN {
    public static Executor A04 = Executors.newCachedThreadPool(new C5MD());
    public final Handler A00;
    public final Set A01;
    public final Set A02;
    public volatile C5NP A03;

    public C5MN(Object obj) {
        this.A02 = new LinkedHashSet(1);
        this.A01 = new LinkedHashSet(1);
        this.A00 = new Handler(Looper.getMainLooper());
        this.A03 = null;
        A00(new C5NP(obj), this);
    }

    public static void A00(C5NP c5np, final C5MN c5mn) {
        if (c5mn.A03 != null) {
            throw AnonymousClass001.A0P("A task may only be set once.");
        }
        c5mn.A03 = c5np;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            A01(c5mn);
        } else {
            c5mn.A00.post(new Runnable() { // from class: X.5NQ
                public static final String __redex_internal_original_name = "FbLottieTask$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C5MN.A01(this.A00);
                }
            });
        }
    }

    public static void A01(C5MN c5mn) {
        C5NP c5np = c5mn.A03;
        if (c5np != null) {
            Object obj = c5np.A00;
            if (obj != null) {
                synchronized (c5mn) {
                    Iterator it = new ArrayList(c5mn.A02).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC161917ht) it.next()).onResult(obj);
                    }
                }
            }
            Throwable th = c5np.A01;
            synchronized (c5mn) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(c5mn.A01);
                if (arrayListA0v.isEmpty()) {
                    QSc.A01("Lottie encountered an error but no failure listener was added:", th);
                } else {
                    Iterator it2 = arrayListA0v.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC161917ht) it2.next()).onResult(th);
                    }
                }
            }
        }
    }

    public synchronized void A02(InterfaceC161917ht interfaceC161917ht) {
        Throwable th;
        C5NP c5np = this.A03;
        if (c5np != null && (th = c5np.A01) != null) {
            interfaceC161917ht.onResult(th);
        }
        this.A01.add(interfaceC161917ht);
    }

    public synchronized void A03(InterfaceC161917ht interfaceC161917ht) {
        Object obj;
        C5NP c5np = this.A03;
        if (c5np != null && (obj = c5np.A00) != null) {
            interfaceC161917ht.onResult(obj);
        }
        this.A02.add(interfaceC161917ht);
    }

    public C5MN(Callable callable, boolean z) {
        this.A02 = new LinkedHashSet(1);
        this.A01 = new LinkedHashSet(1);
        this.A00 = AnonymousClass001.A09();
        this.A03 = null;
        if (z) {
            try {
                A00((C5NP) callable.call(), this);
                return;
            } catch (Throwable th) {
                A00(new C5NP(th), this);
                return;
            }
        }
        Executor executor = A04;
        C5MO c5mo = new C5MO(callable);
        c5mo.A00 = this;
        executor.execute(c5mo);
    }
}
