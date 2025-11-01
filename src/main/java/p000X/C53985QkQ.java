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
import redex.C$StoreFenceHelper;

/* renamed from: X.QkQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53985QkQ {
    public static Executor A04 = Executors.newCachedThreadPool(new C5MD());
    public Set A02 = new LinkedHashSet(1);
    public Set A01 = new LinkedHashSet(1);
    public Handler A00 = AnonymousClass001.A09();
    public volatile C5NP A03 = null;

    public C53985QkQ(Callable callable, boolean z) {
        if (z) {
            try {
                A00((C5NP) callable.call(), this);
            } catch (Throwable th) {
                A00(new C5NP(th), this);
            }
        } else {
            Executor executor = A04;
            C55239RdB c55239RdB = new C55239RdB(callable);
            c55239RdB.A00 = this;
            executor.execute(c55239RdB);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C5NP c5np, final C53985QkQ c53985QkQ) {
        if (c53985QkQ.A03 != null) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(563));
        }
        c53985QkQ.A03 = c5np;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            A01(c53985QkQ);
        } else {
            c53985QkQ.A00.post(new Runnable() { // from class: X.RLP
                public static final String __redex_internal_original_name = "LottieTask$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C53985QkQ.A01(this.A00);
                }
            });
        }
    }

    public static void A01(C53985QkQ c53985QkQ) {
        C5NP c5np = c53985QkQ.A03;
        if (c5np != null) {
            Object obj = c5np.A00;
            if (obj != null) {
                synchronized (c53985QkQ) {
                    Iterator itA1E = AbstractC50864Ofz.A1E(c53985QkQ.A02);
                    while (itA1E.hasNext()) {
                        ((InterfaceC161917ht) itA1E.next()).onResult(obj);
                    }
                }
            }
            Throwable th = c5np.A01;
            synchronized (c53985QkQ) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(c53985QkQ.A01);
                if (arrayListA0v.isEmpty()) {
                    QSc.A01(AbstractC93724aA.A00(761), th);
                } else {
                    Iterator it = arrayListA0v.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC161917ht) it.next()).onResult(th);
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
}
