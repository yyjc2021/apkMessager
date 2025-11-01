package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZT extends AbstractC88894Cm {
    public C25405Bw5 A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25405Bw5 A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(AbstractC88894Cm abstractC88894Cm) {
        this.A00.A00 = abstractC88894Cm.A2N();
        this.A02.set(0);
    }

    public void A2Q(AbstractC88894Cm abstractC88894Cm) {
        this.A00.A01 = abstractC88894Cm.A2N();
        this.A02.set(1);
    }

    public void A2R(C1GB c1gb) {
        this.A00.A00 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(0);
    }

    public void A2S(C1GB c1gb) {
        this.A00.A01 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(1);
    }
}
