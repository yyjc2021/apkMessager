package p000X;

/* renamed from: X.8RV */
/* loaded from: classes5.dex */
public final class C8RV extends AbstractC63382tr {
    public static final C8RV A00 = new C8RV();

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        C42511tp.A01.A00.A05(runnable, true, false);
    }

    @Override // p000X.AbstractC63382tr
    public void dispatchYield(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        C42511tp.A01.A00.A05(runnable, true, true);
    }

    @Override // p000X.AbstractC63382tr
    public AbstractC63382tr limitedParallelism(int i, String str) {
        C8RW.A01(i);
        return i >= AbstractC42541ts.A02 ? C8RW.A00(str, this) : super.limitedParallelism(i, str);
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        return "Dispatchers.IO";
    }
}
