package p000X;

import java.util.BitSet;

/* renamed from: X.86z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1732486z extends AbstractC88894Cm {
    public C41681s6 A00;
    public C1732386y A01;
    public final BitSet A02;
    public final String[] A03;

    public C1732486z(C41681s6 c41681s6, C1732386y c1732386y) {
        super(c1732386y, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "migTextColor", "migTextStyle"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c1732386y;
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
