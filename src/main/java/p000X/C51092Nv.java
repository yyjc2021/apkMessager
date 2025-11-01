package p000X;

/* renamed from: X.2Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51092Nv implements C4D0 {
    public InterfaceC09530Lf A00;
    public final C2JG A01;

    public C51092Nv(C2JG c2jg, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(c2jg, 1);
        C24750yX.A0G(interfaceC09530Lf, 2);
        this.A01 = c2jg;
        this.A00 = interfaceC09530Lf;
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A00;
    }
}
