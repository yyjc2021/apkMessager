package p000X;

import java.util.BitSet;

/* renamed from: X.5yy */
/* loaded from: classes4.dex */
public final class C127175yy extends AbstractC88894Cm {
    public C41681s6 A00;
    public C127165yx A01;
    public final BitSet A02;
    public final String[] A03;

    public C127175yy(C41681s6 c41681s6, C127165yx c127165yx) {
        super(c127165yx, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "montageCard"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c127165yx;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C127165yx A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
