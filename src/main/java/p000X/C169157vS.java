package p000X;

import java.util.BitSet;

/* renamed from: X.7vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169157vS extends AbstractC88894Cm {
    public C41681s6 A00;
    public C169127vP A01;
    public final BitSet A02;
    public final String[] A03;

    public C169157vS(C41681s6 c41681s6, C169127vP c169127vP) {
        super(c169127vP, c41681s6, 0, 0);
        this.A03 = new String[]{"component"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c169127vP;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C169127vP A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
