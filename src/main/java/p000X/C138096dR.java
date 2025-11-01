package p000X;

import java.util.BitSet;

/* renamed from: X.6dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138096dR extends AbstractC88894Cm {
    public C41681s6 A00;
    public C138086dQ A01;
    public final BitSet A02;
    public final String[] A03;

    public C138096dR(C41681s6 c41681s6, C138086dQ c138086dQ) {
        super(c138086dQ, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "profileConfig"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c138086dQ;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C138086dQ A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
