package p000X;

import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EGQ extends AbstractC88894Cm {
    public C41681s6 A00;
    public EGP A01;
    public final BitSet A02;
    public final String[] A03;

    public EGQ(C41681s6 c41681s6, EGP egp) {
        super(egp, c41681s6, 0, 0);
        this.A03 = new String[]{"heightProp"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = egp;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public EGP A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = super.A02.A01(f);
        this.A02.set(0);
    }
}
