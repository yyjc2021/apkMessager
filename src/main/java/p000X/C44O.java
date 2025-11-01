package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.44O, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C44O implements Runnable {
    public static final String __redex_internal_original_name = "StatefulRunnable";
    public final AtomicInteger A00 = new AtomicInteger(0);

    public void A01() {
        if (this.A00.compareAndSet(0, 2)) {
            A02();
        }
    }

    public abstract void A02();

    public abstract void A03(Exception exc);

    public abstract void A04(Object obj);

    public abstract Object A05();

    public abstract void A06(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.A00;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object objA05 = A05();
                atomicInteger.set(3);
                try {
                    A04(objA05);
                } finally {
                    A06(objA05);
                }
            } catch (Exception e) {
                atomicInteger.set(4);
                A03(e);
            }
        }
    }
}
