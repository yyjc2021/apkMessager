package p000X;

/* renamed from: X.AbV, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21856AbV extends AbstractC63382tr implements InterfaceC22154Age {
    public String A00;
    public AbstractC63382tr A01;
    public /* synthetic */ InterfaceC22154Age A02;

    @Override // p000X.InterfaceC22154Age
    public InterfaceC76093eU BUw(Runnable runnable, InterfaceC09530Lf interfaceC09530Lf, long j) {
        return this.A02.BUw(runnable, interfaceC09530Lf, j);
    }

    @Override // p000X.InterfaceC22154Age
    public void Cu4(InterfaceC89104Dm interfaceC89104Dm, long j) {
        this.A02.Cu4(interfaceC89104Dm, j);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        this.A01.dispatch(interfaceC09530Lf, runnable);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatchYield(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        this.A01.dispatchYield(interfaceC09530Lf, runnable);
    }

    @Override // p000X.AbstractC63382tr
    public boolean isDispatchNeeded(InterfaceC09530Lf interfaceC09530Lf) {
        return this.A01.isDispatchNeeded(interfaceC09530Lf);
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return this.A00;
    }
}
