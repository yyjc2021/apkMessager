package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.3kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78373kY extends AbstractC63382tr implements InterfaceC22154Age {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A06 = AtomicIntegerFieldUpdater.newUpdater(C78373kY.class, "runningWorkers$volatile");
    public final AbstractC63382tr A00;
    public final int A01;
    public final Object A02;
    public final String A03;
    public final C63402tt A04;
    public final /* synthetic */ InterfaceC22154Age A05;
    public volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public C78373kY(String str, AbstractC63382tr abstractC63382tr, int i) {
        InterfaceC22154Age interfaceC22154Age;
        this.A05 = (!(abstractC63382tr instanceof InterfaceC22154Age) || (interfaceC22154Age = (InterfaceC22154Age) abstractC63382tr) == null) ? AbstractC119315jt.A00 : interfaceC22154Age;
        this.A00 = abstractC63382tr;
        this.A01 = i;
        this.A03 = str;
        C63402tt c63402tt = new C63402tt();
        c63402tt._cur$volatile = new C42601ty(8, false);
        this.A04 = c63402tt;
        this.A02 = new Object();
    }

    public static final Runnable A00(C78373kY c78373kY) {
        while (true) {
            C63402tt c63402tt = c78373kY.A04;
            Runnable runnable = (Runnable) c63402tt.A01();
            if (runnable != null) {
                return runnable;
            }
            synchronized (c78373kY.A02) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A06;
                atomicIntegerFieldUpdater.decrementAndGet(c78373kY);
                if (c63402tt.A00() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(c78373kY);
            }
        }
    }

    private final boolean A01() {
        synchronized (this.A02) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A06;
            if (atomicIntegerFieldUpdater.get(this) >= this.A01) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p000X.InterfaceC22154Age
    public InterfaceC76093eU BUw(Runnable runnable, InterfaceC09530Lf interfaceC09530Lf, long j) {
        return this.A05.BUw(runnable, interfaceC09530Lf, j);
    }

    @Override // p000X.InterfaceC22154Age
    public void Cu4(InterfaceC89104Dm interfaceC89104Dm, long j) {
        this.A05.Cu4(interfaceC89104Dm, j);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        Runnable runnableA00;
        this.A04.A02(runnable);
        if (A06.get(this) >= this.A01 || !A01() || (runnableA00 = A00(this)) == null) {
            return;
        }
        this.A00.dispatch(this, new RunnableC78393kb(runnableA00, this));
    }

    @Override // p000X.AbstractC63382tr
    public void dispatchYield(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        Runnable runnableA00;
        this.A04.A02(runnable);
        if (A06.get(this) >= this.A01 || !A01() || (runnableA00 = A00(this)) == null) {
            return;
        }
        this.A00.dispatchYield(this, new RunnableC78393kb(runnableA00, this));
    }

    @Override // p000X.AbstractC63382tr
    public AbstractC63382tr limitedParallelism(int i, String str) {
        C8RW.A01(i);
        return i >= this.A01 ? C8RW.A00(str, this) : super.limitedParallelism(i, str);
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        String str = this.A03;
        if (str != null) {
            return str;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        sbA0k.append(".limitedParallelism(");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
