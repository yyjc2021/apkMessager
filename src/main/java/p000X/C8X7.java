package p000X;

import java.util.BitSet;

/* renamed from: X.8X7 */
/* loaded from: classes5.dex */
public final class C8X7 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8X6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C8X7(C41681s6 c41681s6, C8X6 c8x6) {
        super(c8x6, c41681s6, 0, 0);
        this.A03 = new String[]{"extraDataGenerators", "fbUserSession", "merlinManager", "merlinTrackable"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c8x6;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
