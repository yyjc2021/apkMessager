package p000X;

import java.util.BitSet;

/* renamed from: X.ApG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22654ApG extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22591AoA A01;
    public final BitSet A02;
    public final String[] A03;

    public C22654ApG(C41681s6 c41681s6, C22591AoA c22591AoA) {
        super(c22591AoA, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "highlightsStoriesViewModelItem", "impressionTracker", "innerTilePadding", "listener", "migColorScheme", "model", "tileHeight", "tilePadding", "tileWidth"};
        BitSet bitSet = new BitSet(10);
        this.A02 = bitSet;
        this.A01 = c22591AoA;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 10);
        return this.A01;
    }
}
