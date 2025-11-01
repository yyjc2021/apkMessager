package p000X;

import java.util.BitSet;

/* renamed from: X.5n8 */
/* loaded from: classes4.dex */
public final class C121055n8 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C120885mr A01;
    public final BitSet A02;
    public final String[] A03;

    public C121055n8(C41681s6 c41681s6, C120885mr c120885mr) {
        super(c120885mr, c41681s6, 0, 0);
        this.A03 = new String[]{"section"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c120885mr;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
