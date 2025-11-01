package p000X;

import java.util.BitSet;

/* renamed from: X.85D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85D extends AbstractC88894Cm {
    public C41681s6 A00;
    public C85C A01;
    public final BitSet A02;
    public final String[] A03;

    public C85D(C41681s6 c41681s6, C85C c85c) {
        super(c85c, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "decreaseBottomPadding", "eventPublisher", "fbUserSession", "isGroupThread", "message", "renderableMessage", "threadKey", "threadParticipants", "threadTileViewDataFactory", "tileBadge"};
        BitSet bitSet = new BitSet(11);
        this.A02 = bitSet;
        this.A01 = c85c;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 11);
        return this.A01;
    }
}
