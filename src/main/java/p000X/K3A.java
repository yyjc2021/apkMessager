package p000X;

/* loaded from: classes8.dex */
public final class K3A implements InterfaceC161907hs {

    /* renamed from: $t */
    public final int f2351$t;
    public final int A00;
    public final Object A01;

    public K3A(C5MC c5mc, int i, int i2) {
        this.f2351$t = i2;
        this.A01 = c5mc;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC161907hs
    public final void Ct8() {
        int i = this.f2351$t;
        Object obj = this.A01;
        if (i != 0) {
            ((C5MC) obj).A0A(this.A00);
        } else {
            C5MC.A04((C5MC) obj, this.A00);
        }
    }
}
