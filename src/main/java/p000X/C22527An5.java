package p000X;

import java.util.BitSet;

/* renamed from: X.An5 */
/* loaded from: classes6.dex */
public final class C22527An5 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22526An4 A01;
    public final BitSet A02;
    public final String[] A03;

    public C22527An5(C41681s6 c41681s6, C22526An4 c22526An4) {
        super(c22526An4, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "reaction"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c22526An4;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22526An4 A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2P */
    public void A0U(float f) {
        super.A0U(f);
        this.A01.A00 = f;
    }
}
