package p000X;

/* renamed from: X.GfC */
/* loaded from: classes7.dex */
public final class C34780GfC implements InterfaceC162087iA {
    public final C273418w A00 = C273318u.A00(99080);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return true;
        }
        C51D c51d = (C51D) ((C33694Ftw) C273418w.A0D(this.A00)).A00.get();
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        C48c c48cA0V = C18P.A0V(c51d.A00);
        c48cA0V.CkB(C51D.A01, jCurrentTimeMillis);
        c48cA0V.commit();
        return true;
    }
}
