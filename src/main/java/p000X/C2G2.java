package p000X;

/* renamed from: X.2G2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2G2 implements InterfaceC89304El {
    public final C4FA A00;
    public final C49402Fq A01;

    public C2G2(C4FA c4fa, C49402Fq c49402Fq) {
        this.A00 = c4fa;
        this.A01 = c49402Fq;
    }

    @Override // p000X.InterfaceC89304El
    public InterfaceC44614KzY AD9(C49632Go c49632Go, int i, int i2) {
        Object obj = c49632Go.A02;
        c49632Go.A02 = null;
        Object obj2 = c49632Go.A01;
        c49632Go.A01 = null;
        C2HH c2hh = new C2HH(c49632Go, obj, obj2);
        C4FA c4fa = this.A00;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        final C2HS c2hsBdb = c4fa.Bdb(c2hh, AbstractC49552Gg.A00(i, i2));
        final C49462Fx c49462Fx = this.A01.A02;
        return new InterfaceC44614KzY() { // from class: X.2HT
            @Override // p000X.InterfaceC44614KzY
            public InterfaceC44614KzY AeS(int i3) {
                throw AnonymousClass001.A0q("A PrimitiveLayoutResult has no children");
            }

            @Override // p000X.InterfaceC44614KzY
            public int Aea() {
                return 0;
            }

            @Override // p000X.InterfaceC44614KzY
            public Object Avo() {
                return c2hsBdb.A02;
            }

            @Override // p000X.InterfaceC44614KzY
            public int B4A() {
                return 0;
            }

            @Override // p000X.InterfaceC44614KzY
            public int B4B() {
                return 0;
            }

            @Override // p000X.InterfaceC44614KzY
            public int B4C() {
                return 0;
            }

            @Override // p000X.InterfaceC44614KzY
            public int B4E() {
                return 0;
            }

            @Override // p000X.InterfaceC44614KzY
            public AbstractC89014Dc B9f() {
                return c49462Fx;
            }

            @Override // p000X.InterfaceC44614KzY
            public int BPA(int i3) {
                throw AnonymousClass001.A0q("A PrimitiveLayoutResult has no children");
            }

            @Override // p000X.InterfaceC44614KzY
            public int BPY(int i3) {
                throw AnonymousClass001.A0q("A PrimitiveLayoutResult has no children");
            }

            @Override // p000X.InterfaceC44614KzY
            public int getHeight() {
                return c2hsBdb.A00;
            }

            @Override // p000X.InterfaceC44614KzY
            public int getWidth() {
                return c2hsBdb.A01;
            }
        };
    }

    @Override // p000X.InterfaceC89304El
    public /* synthetic */ InterfaceC44614KzY ADA(C49632Go c49632Go, long j) {
        return JFA.A00(c49632Go, this, j);
    }
}
