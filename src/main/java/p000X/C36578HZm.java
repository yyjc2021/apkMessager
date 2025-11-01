package p000X;

import java.util.BitSet;

/* renamed from: X.HZm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36578HZm extends AbstractC88894Cm {
    public C41681s6 A00;
    public C36577HZl A01;
    public final BitSet A02;
    public final String[] A03;

    public C36578HZm(C41681s6 c41681s6, C36577HZl c36577HZl) {
        super(c36577HZl, c41681s6, 0, 0);
        this.A03 = new String[]{"adId", "colorScheme", "edgeAlign", "fbUserSession", "fragmentManager", "iceBreakerItem", "isVertical", "messageListCoreBindings", "monotonicClock", "positionIndex", "quickReplyClickHandler", "quickReplyLoggingType", "quickReplySendingManager", "threadKey"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
        this.A02 = bitSetA1D;
        this.A01 = c36577HZl;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 14);
        return this.A01;
    }
}
