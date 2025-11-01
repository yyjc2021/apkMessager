package p000X;

import java.util.BitSet;

/* renamed from: X.8VA */
/* loaded from: classes5.dex */
public final class C8VA extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8V9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C8VA(C41681s6 c41681s6, C8V9 c8v9) {
        super(c8v9, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "childFragmentManager", "contextItems", "fbUserSession", "folderName", "fragmentManager", "isMessageRequestThread", "otherUser", "threadKey", "threadSummary", "threadTileViewData", "threadViewTheme", "title"};
        BitSet bitSet = new BitSet(13);
        this.A02 = bitSet;
        this.A01 = c8v9;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 13);
        return this.A01;
    }
}
