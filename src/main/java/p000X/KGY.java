package p000X;

/* loaded from: classes8.dex */
public final class KGY implements C10l {

    /* renamed from: $t */
    public final int f2414$t;
    public final Object A00;

    public KGY(C40269J7o c40269J7o, int i) {
        this.f2414$t = i;
        if (i != 0) {
            this.A00 = c40269J7o;
        } else {
            this.A00 = c40269J7o;
        }
    }

    @Override // p000X.C10l
    public final Object get() {
        switch (this.f2414$t) {
            case 0:
                return ((C40269J7o) this.A00).A0B.get();
            case 1:
                return C18N.A0g();
            default:
                return ((InterfaceC12750aj) this.A00).get();
        }
    }

    public KGY(InterfaceC12750aj interfaceC12750aj) {
        this.f2414$t = 2;
        this.A00 = interfaceC12750aj;
    }
}
