package p000X;

/* loaded from: classes8.dex */
public final class HUa implements InterfaceC22028AeQ {
    public C6IC A00;
    public C36461HUb A01 = new C36461HUb();

    public final void A00(C6IC c6ic) {
        this.A00 = c6ic;
        C36461HUb c36461HUb = this.A01;
        C6IC c6ic2 = c36461HUb.A00;
        if (c6ic != c6ic2) {
            AbstractC131876Iq.A00(c6ic, c6ic2, c36461HUb.A01);
            c36461HUb.A00 = c6ic;
        }
    }

    @Override // p000X.InterfaceC22028AeQ
    public boolean Cm7(AbstractC1521779z abstractC1521779z) {
        C6IC c6ic = this.A00;
        if (c6ic != null) {
            return c6ic.Cm7(abstractC1521779z);
        }
        C36461HUb c36461HUb = this.A01;
        AbstractC1521779z abstractC1521779z2 = new AbstractC1521779z[]{abstractC1521779z}[0];
        if (abstractC1521779z2 != null) {
            c36461HUb.A01.add(abstractC1521779z2);
        }
        return true;
    }
}
