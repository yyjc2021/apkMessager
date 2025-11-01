package p000X;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* renamed from: X.1tp */
/* loaded from: classes2.dex */
public final class C42511tp extends AbstractC63392ts {
    public static final C42511tp A01 = new C42511tp();
    public ExecutorC42581tw A00 = new ExecutorC42581tw(AbstractC42541ts.A01, AbstractC42541ts.A02, AbstractC42541ts.A03, AbstractC42541ts.A05);

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        ExecutorC42581tw executorC42581tw = this.A00;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC42581tw.A0A;
        executorC42581tw.A05(runnable, false, false);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatchYield(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        ExecutorC42581tw executorC42581tw = this.A00;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC42581tw.A0A;
        executorC42581tw.A05(runnable, false, true);
    }

    @Override // p000X.AbstractC63382tr
    public AbstractC63382tr limitedParallelism(int i, String str) {
        C8RW.A01(i);
        return i >= AbstractC42541ts.A01 ? C8RW.A00(str, this) : super.limitedParallelism(i, str);
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return "Dispatchers.Default";
    }
}
