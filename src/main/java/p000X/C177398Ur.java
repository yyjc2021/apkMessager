package p000X;

import java.util.BitSet;

/* renamed from: X.8Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177398Ur extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8Uq A01;
    public final BitSet A02;
    public final String[] A03;

    public C177398Ur(C41681s6 c41681s6, C8Uq c8Uq) {
        super(c8Uq, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "childFragmentManager", "contextItems", "fbUserSession", "folderName", "fragmentManager", "otherUser", "threadKey", "threadNameViewData", "threadSummary", "threadTileViewData", "threadViewTheme"};
        BitSet bitSet = new BitSet(12);
        this.A02 = bitSet;
        this.A01 = c8Uq;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 12);
        return this.A01;
    }
}
