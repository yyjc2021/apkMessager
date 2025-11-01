package p000X;

import java.util.BitSet;

/* renamed from: X.2Zy */
/* loaded from: classes2.dex */
public final class C53482Zy extends AbstractC88894Cm {
    public C41681s6 A00;
    public C53462Zw A01;
    public final BitSet A02;
    public final String[] A03;

    public C53482Zy(C41681s6 c41681s6, C53462Zw c53462Zw, int i) {
        super(c53462Zw, c41681s6, 0, i);
        this.A03 = new String[]{"params"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c53462Zw;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C53462Zw A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(C53512a1 c53512a1) {
        this.A01.A0B = c53512a1;
        this.A02.set(0);
    }
}
