package p000X;

import java.util.BitSet;

/* renamed from: X.5uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124955uQ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C124945uP A01;
    public final BitSet A02;
    public final String[] A03;

    public C124955uQ(C41681s6 c41681s6, C124945uP c124945uP) {
        super(c124945uP, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "impressionTracker", "inboxTrayEventLogger", "item", "migColorScheme"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c124945uP;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
