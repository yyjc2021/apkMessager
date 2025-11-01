package p000X;

import java.util.BitSet;

/* renamed from: X.95B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95B extends AbstractC88894Cm {
    public C41681s6 A00;
    public C36576HZk A01;
    public final BitSet A02;
    public final String[] A03;

    public C95B(C41681s6 c41681s6, C36576HZk c36576HZk) {
        super(c36576HZk, c41681s6, 0, 0);
        this.A03 = new String[]{"adId", "colorScheme", "fbUserSession", "fragmentManager", "iceBreakerItems", "instructionText", "isVertical", "messageId", "messageListCoreBindings", "privacyTextWithLink", "quickReplyLoggingType", "threadKey"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        this.A02 = bitSetA1D;
        this.A01 = c36576HZk;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 12);
        return this.A01;
    }
}
