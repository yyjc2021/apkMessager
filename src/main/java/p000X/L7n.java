package p000X;

/* loaded from: classes9.dex */
public abstract class L7n implements OXT {
    public final AbstractC44830L7m A00;

    public L7n(AbstractC44830L7m abstractC44830L7m) {
        this.A00 = abstractC44830L7m;
    }

    public abstract int A00();

    public abstract boolean A01(Object obj);

    @Override // p000X.OXT
    public boolean BWG(C101824pG c101824pG) {
        return BRG(c101824pG) && A01(this.A00.A00());
    }

    @Override // p000X.OXT
    public C0G7 DFR(C101884pM c101884pM) {
        return C0G6.A00(new L74(this, (InterfaceC09350Kg) null, 36));
    }
}
