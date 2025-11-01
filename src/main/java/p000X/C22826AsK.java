package p000X;

import java.util.BitSet;

/* renamed from: X.AsK */
/* loaded from: classes6.dex */
public final class C22826AsK extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22827AsL A01;
    public final BitSet A02;
    public final String[] A03;

    public C22826AsK(C41681s6 c41681s6, C22827AsL c22827AsL) {
        super(c22827AsL, c41681s6, 0, 0);
        this.A03 = new String[]{"childComponent"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = c22827AsL;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static C26u A06(C26u c26u, C41681s6 c41681s6, C28u c28u) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A1o(c28u);
        c22826AsKA05.A2R(c26u.A00);
        c26uA01.A2P(c22826AsKA05.A2N());
        return c26uA01;
    }

    public static void A07(C1GB c1gb, C2H4 c2h4, C22826AsK c22826AsK) {
        c22826AsK.A2R(c1gb);
        c2h4.A00(c22826AsK.A2N());
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22827AsL A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = AbstractC22352AkD.A01(this, f);
    }

    public void A2Q(AbstractC88894Cm abstractC88894Cm) {
        this.A01.A02 = abstractC88894Cm.A2N();
        this.A02.set(0);
    }

    public void A2R(C1GB c1gb) {
        this.A01.A02 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(0);
    }

    public void A2S(boolean z) {
        this.A01.A04 = z;
    }
}
