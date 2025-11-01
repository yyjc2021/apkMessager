package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZA extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25406Bw6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25406Bw6 A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(AbstractC88894Cm abstractC88894Cm) {
        this.A01.A01 = abstractC88894Cm.A2N();
        this.A02.set(0);
    }

    public void A2Q(C1GB c1gb) {
        this.A01.A01 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(0);
    }
}
