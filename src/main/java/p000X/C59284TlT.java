package p000X;

/* renamed from: X.TlT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59284TlT implements InterfaceC60128U9s {
    public final /* synthetic */ InterfaceC60128U9s A00;
    public final /* synthetic */ C59291Tlf A01;
    public final /* synthetic */ UAN A02;

    public C59284TlT(InterfaceC60128U9s interfaceC60128U9s, C59291Tlf c59291Tlf, UAN uan) {
        this.A01 = c59291Tlf;
        this.A02 = uan;
        this.A00 = interfaceC60128U9s;
    }

    @Override // p000X.InterfaceC60128U9s
    public void accept(Object obj) {
        this.A02.A3g(this.A00, obj);
    }

    @Override // p000X.InterfaceC60128U9s
    public void close() {
        this.A02.CXA();
        this.A00.close();
    }
}
