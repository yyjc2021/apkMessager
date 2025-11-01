package p000X;

import java.util.BitSet;

/* renamed from: X.2m3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2m3 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C57722iF A01;
    public final BitSet A02;
    public final String[] A03;

    public C2m3(C41681s6 c41681s6, C57722iF c57722iF) {
        super(c57722iF, c41681s6, 0, 0);
        this.A03 = new String[]{"clickListener", "colorScheme", "fbUserSession", "impressionTracker", "inboxCloseConnectionItem", "inboxTrayEventLogger"};
        BitSet bitSet = new BitSet(6);
        this.A02 = bitSet;
        this.A01 = c57722iF;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 6);
        C18Q.A0O(this);
        return this.A01;
    }
}
