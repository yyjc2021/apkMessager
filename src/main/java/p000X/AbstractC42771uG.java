package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1uG */
/* loaded from: classes2.dex */
public abstract class AbstractC42771uG {
    public static final ThreadLocal A00 = new ThreadLocal();

    public static final AbstractC42781uH A00() {
        ThreadLocal threadLocal = A00;
        AbstractC42781uH abstractC42781uH = (AbstractC42781uH) threadLocal.get();
        if (abstractC42781uH != null) {
            return abstractC42781uH;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC42791uI.A01;
        C42801uJ c42801uJ = new AbstractC42791uI(Thread.currentThread()) { // from class: X.1uJ
            public final Thread A00;

            public C42801uJ(Thread thread) {
                this.A00 = thread;
            }

            @Override // p000X.AbstractC88484Ai
            public Thread A07() {
                return this.A00;
            }
        };
        threadLocal.set(c42801uJ);
        return c42801uJ;
    }
}
