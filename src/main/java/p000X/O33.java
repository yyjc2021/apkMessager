package p000X;

/* loaded from: classes9.dex */
public final class O33 implements OVP {
    public static final OVP A03 = new O30();
    public Object A00;
    public final O6E A01 = new O6E();
    public volatile OVP A02;

    public O33(OVP ovp) {
        this.A02 = ovp;
    }

    @Override // p000X.OVP
    public final Object DNX() {
        OVP ovp = this.A02;
        OVP ovp2 = A03;
        if (ovp != ovp2) {
            synchronized (this.A01) {
                if (this.A02 != ovp2) {
                    Object objDNX = this.A02.DNX();
                    this.A00 = objDNX;
                    this.A02 = ovp2;
                    return objDNX;
                }
            }
        }
        return this.A00;
    }

    public final String toString() {
        Object objA0k = this.A02;
        if (objA0k == A03) {
            objA0k = AbstractC10760Rg.A0k(C18M.A00(670), String.valueOf(this.A00), ">");
        }
        return AbstractC10760Rg.A0k(C18M.A00(851), String.valueOf(objA0k), ")");
    }
}
