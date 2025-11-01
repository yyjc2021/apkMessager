package p000X;

/* loaded from: classes7.dex */
public final class HH1 implements InterfaceC17470kT {
    public final /* synthetic */ C31768EsK A00;
    public final /* synthetic */ G65 A01;
    public final /* synthetic */ G5z A02;
    public final /* synthetic */ String A03;

    public HH1(C31768EsK c31768EsK, G65 g65, G5z g5z, String str) {
        this.A02 = g5z;
        this.A03 = str;
        this.A01 = g65;
        this.A00 = c31768EsK;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        G8Y g8y;
        BTN btn = (BTN) obj;
        G5z g5z = this.A02;
        String str = this.A03;
        G65 g65 = this.A01;
        C31760EsA c31760EsA = (C31760EsA) btn.A00;
        boolean z = btn.A01;
        C31768EsK c31768EsK = this.A00;
        synchronized (g5z) {
            C273418w.A0G(g5z.A03);
            if (!C18N.A1X(C1CO.A05(g5z.A00), 72342084082278614L) || (g8y = g65.A01) == null || !g8y.A00(str)) {
                if (c31768EsK != null) {
                    c31768EsK.A00 = c31760EsA.A00();
                }
                if (z) {
                    GI4 gi4 = (GI4) C273418w.A0D(g5z.A01);
                    C24750yX.A0G(str, 0);
                    if (gi4.A00 != str.hashCode()) {
                        GI4.A00(gi4);
                    } else {
                        C273418w.A0C(gi4.A01).markerEnd(282134152, gi4.A00, (short) 2);
                        gi4.A00 = -1;
                    }
                }
                g5z.A09 = c31760EsA;
                g5z.A0E = true;
                g5z.A0D = z;
                C35326Gq8 c35326Gq8 = g5z.A05;
                if (c35326Gq8 != null) {
                    AbstractC93754aD.A1N(str, g65, 1);
                    C35326Gq8.A02(c31768EsK, g65, c35326Gq8, str);
                }
            }
        }
        return C0Es.A00;
    }
}
