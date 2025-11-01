package p000X;

import java.util.BitSet;

/* renamed from: X.8ZV */
/* loaded from: classes5.dex */
public final class C8ZV extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8ZU A01;
    public final BitSet A02;
    public final String[] A03;

    public C8ZV(C41681s6 c41681s6, C8ZU c8zu) {
        super(c8zu, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "fbUserSession", "theme", "viewModel"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c8zu;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C8ZU A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
