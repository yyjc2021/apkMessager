package p000X;

import java.util.BitSet;

/* renamed from: X.8lB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183998lB extends AbstractC88894Cm {
    public C41681s6 A00;
    public C183988lA A01;
    public final BitSet A02;
    public final String[] A03;

    public C183998lB(C41681s6 c41681s6, C183988lA c183988lA) {
        super(c183988lA, c41681s6, 0, 0);
        this.A03 = new String[]{"colorStrategy", "fbUserSession", "hasUserReacted", "item", "listener", "reactions", "theme", "threadCapabilities"};
        BitSet bitSet = new BitSet(8);
        this.A02 = bitSet;
        this.A01 = c183988lA;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 8);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
