package p000X;

import java.util.BitSet;

/* renamed from: X.20n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C460520n extends AbstractC88894Cm {
    public C41681s6 A00;
    public C460420m A01;
    public final BitSet A02;
    public final String[] A03;

    public C460520n(C41681s6 c41681s6, C460420m c460420m) {
        super(c460420m, c41681s6, 0, 0);
        this.A03 = new String[]{"addTopDivider", "colorScheme", "currentTabIndex", "environment", "fbUserSession", "tabContentInterface", "tabs"};
        BitSet bitSet = new BitSet(7);
        this.A02 = bitSet;
        this.A01 = c460420m;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 7);
        C18Q.A0O(this);
        return this.A01;
    }
}
