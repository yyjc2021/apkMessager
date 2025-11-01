package p000X;

import java.util.BitSet;

/* renamed from: X.7xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170557xn extends AbstractC88894Cm {
    public C41681s6 A00;
    public C170547xm A01;
    public final BitSet A02;
    public final String[] A03;

    public C170557xn(C41681s6 c41681s6, C170547xm c170547xm) {
        super(c170547xm, c41681s6, 0, 0);
        this.A03 = new String[]{"delegate"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c170547xm;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C170547xm A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(C1GB c1gb) {
        this.A01.A01 = c1gb == null ? null : c1gb.makeShallowCopy();
        this.A02.set(0);
    }
}
