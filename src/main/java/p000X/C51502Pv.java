package p000X;

import java.util.BitSet;

/* renamed from: X.2Pv */
/* loaded from: classes2.dex */
public final class C51502Pv extends C4DK {
    public C44101wk A00;
    public C2Pu A01;
    public final BitSet A02;
    public final String[] A03;

    public C51502Pv(C44101wk c44101wk, C2Pu c2Pu) {
        super(c2Pu, c44101wk);
        this.A03 = new String[]{"component"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c2Pu;
        this.A00 = c44101wk;
        bitSet.clear();
    }

    @Override // p000X.C4DK
    /* renamed from: A02 */
    public C2Pu A01() {
        C4DK.A00(this.A02, this.A03, 1);
        return this.A01;
    }

    public final void A03() {
        A06(Boolean.TRUE);
    }

    public void A04(AbstractC88894Cm abstractC88894Cm) {
        this.A01.A00 = abstractC88894Cm == null ? null : abstractC88894Cm.A2N();
        this.A02.set(0);
    }

    public void A05(C1GB c1gb) {
        this.A01.A00 = c1gb == null ? null : c1gb.makeShallowCopy();
        this.A02.set(0);
    }

    public void A06(Boolean bool) {
        this.A01.A01 = bool;
    }
}
