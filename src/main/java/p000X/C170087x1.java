package p000X;

import java.util.BitSet;

/* renamed from: X.7x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170087x1 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C170077x0 A01;
    public final BitSet A02;
    public final String[] A03;

    public C170087x1(C41681s6 c41681s6, C170077x0 c170077x0) {
        super(c170077x0, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "colorScheme", "fbUserSession", "message", "messageAuthor", "messageGrouping", "photoBottomMargin", "renderedMessage", "tileBadge", "unfilteredMenuItems", "vaultContext"};
        BitSet bitSet = new BitSet(11);
        this.A02 = bitSet;
        this.A01 = c170077x0;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 11);
        return this.A01;
    }
}
