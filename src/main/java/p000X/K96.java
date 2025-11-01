package p000X;

/* loaded from: classes8.dex */
public final class K96 implements InterfaceC163537kc {
    public final /* synthetic */ C55J A00;

    public K96(C55J c55j) {
        this.A00 = c55j;
    }

    @Override // p000X.InterfaceC163537kc
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C36992Hgg AK8(C4LQ c4lq) {
        C55P c55p = ((C6QN) c4lq).A01;
        try {
            C55J c55j = this.A00;
            C6QO c6qoA00 = C55J.A00(c55j, c55p);
            c55j.A01 = c6qoA00;
            return new C36992Hgg(c6qoA00);
        } catch (C79373mT unused) {
            return null;
        }
    }

    @Override // p000X.InterfaceC163537kc
    public boolean DEH(C4LQ c4lq) {
        return c4lq instanceof C6QN;
    }
}
