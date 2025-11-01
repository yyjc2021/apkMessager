package p000X;

import java.util.BitSet;

/* renamed from: X.2aH */
/* loaded from: classes2.dex */
public final class C53672aH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C53662aG A01;
    public final BitSet A02;
    public final String[] A03;

    public C53672aH(C41681s6 c41681s6, C53662aG c53662aG) {
        super(c53662aG, c41681s6, 0, 0);
        this.A03 = new String[]{"data", "fbUserSession", "textColor", "textSize"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c53662aG;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C53662aG A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
