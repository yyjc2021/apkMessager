package p000X;

/* loaded from: classes8.dex */
public final class KAJ implements InterfaceC90524Kj {
    public final /* synthetic */ KGN A00;

    public KAJ(KGN kgn) {
        this.A00 = kgn;
    }

    @Override // p000X.InterfaceC90524Kj
    public final C4Ln B9b(int i) {
        C37521HsG c37521HsG = this.A00.A09;
        C2IO.A02(null);
        J8E j8e = (J8E) AbstractC12100Xa.A0a(c37521HsG.A01, C37521HsG.A00(c37521HsG, i, i));
        if (j8e != null) {
            return j8e.A01;
        }
        throw AnonymousClass001.A0P("Trying to find a child item out of range!");
    }
}
