package p000X;

/* renamed from: X.AAm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21156AAm implements InterfaceC22302AjP {
    public final /* synthetic */ InterfaceC22084AfR A00;
    public final /* synthetic */ C8FU A01;

    public C21156AAm(InterfaceC22084AfR interfaceC22084AfR, C8FU c8fu) {
        this.A01 = c8fu;
        this.A00 = interfaceC22084AfR;
    }

    @Override // p000X.InterfaceC22097Aff
    public void ASQ(Exception exc) {
    }

    @Override // p000X.InterfaceC22302AjP
    public void C3r(Exception exc) {
        this.A00.onFailure(exc);
    }

    @Override // p000X.InterfaceC22302AjP
    public /* bridge */ /* synthetic */ void CYP() {
        this.A00.CYM();
    }

    @Override // p000X.InterfaceC22097Aff
    public /* bridge */ /* synthetic */ void DE3() {
    }
}
