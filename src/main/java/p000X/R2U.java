package p000X;

/* loaded from: classes10.dex */
public final class R2U implements InterfaceC44414KwI {

    /* renamed from: $t */
    public final int f3163$t;
    public final Object A00;

    public R2U(Object obj, int i) {
        this.f3163$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44414KwI
    public void BnD() {
    }

    @Override // p000X.InterfaceC44414KwI
    public void BnE() {
        QE1 qe1;
        if (this.f3163$t != 0 || (qe1 = ((C53457QId) this.A00).A00) == null) {
            return;
        }
        AnonymousClass001.A09().post(new RLQ(qe1));
    }
}
