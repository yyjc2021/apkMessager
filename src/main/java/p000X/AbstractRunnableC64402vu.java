package p000X;

/* renamed from: X.2vu */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC64402vu implements Runnable, Comparable, InterfaceC76093eU, InterfaceC75503dA {
    public static final String __redex_internal_original_name = "EventLoopImplBase$DelayedTask";
    public int A00;
    public long A01;
    public volatile Object _heap;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        long j = this.A01 - ((AbstractRunnableC64402vu) obj).A01;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // p000X.InterfaceC76093eU
    public final void dispose() {
        C119345jw c119345jw;
        synchronized (this) {
            Object obj = this._heap;
            C0AO c0ao = C4rO.A01;
            if (obj != c0ao) {
                if ((obj instanceof C119345jw) && (c119345jw = (C119345jw) obj) != null) {
                    synchronized (c119345jw) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof C102954rN) && ((C102954rN) obj2) != null) {
                            c119345jw.A03(this.A00);
                        }
                    }
                }
                this._heap = c0ao;
            }
        }
    }

    public String toString() {
        return AbstractC10760Rg.A0S("Delayed[nanos=", ']', this.A01);
    }
}
