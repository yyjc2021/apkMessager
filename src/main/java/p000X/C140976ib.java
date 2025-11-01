package p000X;

/* renamed from: X.6ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140976ib implements C4D0, AutoCloseable {
    public final InterfaceC09530Lf A00;

    public C140976ib(InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 1);
        this.A00 = interfaceC09530Lf;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        AbstractC42901uW.A03(null, this.A00);
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A00;
    }
}
