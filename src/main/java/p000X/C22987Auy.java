package p000X;

import java.util.BitSet;

/* renamed from: X.Auy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22987Auy extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22986Aux A01;
    public final BitSet A02;
    public final String[] A03;

    public C22987Auy(C41681s6 c41681s6, C22986Aux c22986Aux) {
        super(c22986Aux, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22986Aux;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C22986Aux A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2P, reason: merged with bridge method [inline-methods] */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A04 = z;
    }
}
