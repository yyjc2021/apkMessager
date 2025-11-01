package p000X;

/* renamed from: X.2OB */
/* loaded from: classes2.dex */
public final class C2OB implements C4D0 {
    public final C20F A00;
    public final InterfaceC09530Lf A01;

    public C2OB(C20F c20f, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 2);
        this.A00 = c20f;
        this.A01 = interfaceC09530Lf;
        if (c20f.A01.BaW()) {
            AbstractC42901uW.A03(null, this.A01);
        }
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A01;
    }
}
