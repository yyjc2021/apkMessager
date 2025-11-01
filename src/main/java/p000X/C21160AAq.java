package p000X;

/* renamed from: X.AAq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21160AAq implements InterfaceC22097Aff {

    /* renamed from: $t */
    public final int f755$t;
    public final Object A00;
    public final Object A01;

    public C21160AAq(InterfaceC22084AfR interfaceC22084AfR, C8FU c8fu, int i) {
        this.f755$t = i;
        this.A00 = c8fu;
        this.A01 = interfaceC22084AfR;
    }

    @Override // p000X.InterfaceC22097Aff
    public void ASQ(Exception exc) {
        ((InterfaceC22084AfR) this.A01).onFailure(exc);
    }

    @Override // p000X.InterfaceC22097Aff
    public /* bridge */ /* synthetic */ void DE3() {
        ((InterfaceC22084AfR) this.A01).CYM();
    }
}
