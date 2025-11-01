package p000X;

import java.util.BitSet;

/* renamed from: X.89H, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C89H extends AbstractC88894Cm {
    public C41681s6 A00;
    public C89G A01;
    public final BitSet A02;
    public final String[] A03;

    public C89H(C41681s6 c41681s6, C89G c89g) {
        super(c89g, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "playerBehaviorAggregator", "playerOrigin", "playerType", "videoId"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c89g;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 5);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
