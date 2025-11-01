package p000X;

import java.util.BitSet;

/* renamed from: X.7yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170807yD extends AbstractC88894Cm {
    public C41681s6 A00;
    public C170797yC A01;
    public final BitSet A02;
    public final String[] A03;

    public C170807yD(C41681s6 c41681s6, C170797yC c170797yC) {
        super(c170797yC, c41681s6, 0, 0);
        this.A03 = new String[]{"drawableFactory", "fbUserSession", "pileBackgroundColor"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c170797yC;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C170797yC A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
