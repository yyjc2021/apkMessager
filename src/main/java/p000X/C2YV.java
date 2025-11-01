package p000X;

import java.util.BitSet;

/* renamed from: X.2YV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2YV extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2YU A01;
    public final BitSet A02;
    public final String[] A03;

    public C2YV(C41681s6 c41681s6, C2YU c2yu) {
        super(c2yu, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "threadTileViewData"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c2yu;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
