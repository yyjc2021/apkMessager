package p000X;

/* renamed from: X.Gvc */
/* loaded from: classes7.dex */
public final class C35601Gvc implements InterfaceC36385HQk {

    /* renamed from: $t */
    public final int f1934$t;
    public final Object A00;

    public C35601Gvc(Object obj, int i) {
        this.f1934$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36385HQk
    public void BnV(Integer num) {
    }

    @Override // p000X.InterfaceC36385HQk
    public void Bne(Integer num) {
    }

    @Override // p000X.InterfaceC36385HQk
    public void Bnf(Integer num) {
    }

    @Override // p000X.InterfaceC36385HQk
    public void onDismiss() {
        if (this.f1934$t != 0) {
            ((C35571GuY) this.A00).A02.A01();
            return;
        }
        C34400GPo c34400GPo = (C34400GPo) this.A00;
        if (ECH.A1b(c34400GPo.A01)) {
            C34400GPo.A00(c34400GPo).A1e(false);
        }
    }
}
