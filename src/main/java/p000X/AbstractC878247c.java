package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.47c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC878247c extends C4E8 implements InterfaceC88474Ah {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A01 = AtomicIntegerFieldUpdater.newUpdater(AbstractC878247c.class, "cleanedAndPointers$volatile");
    public final long A00;
    public volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC878247c(AbstractC878247c abstractC878247c, int i, long j) {
        this._prev$volatile = abstractC878247c;
        this.A00 = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    public abstract int A04();

    public final void A05() {
        if (A01.incrementAndGet(this) == A04()) {
            A02();
        }
    }

    public abstract void A06(int i);

    @NeverInline
    public final boolean A07() {
        return A01.addAndGet(this, -65536) == A04() && A00() != null;
    }

    @NeverInline
    public final boolean A08() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A01;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i == A04() && A00() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
