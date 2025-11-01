package p000X;

import java.util.BitSet;

/* renamed from: X.2Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51602Qf extends AbstractC88894Cm {
    public C41681s6 A00;
    public C51592Qe A01;
    public final BitSet A02;
    public final String[] A03;

    public C51602Qf(C41681s6 c41681s6, C51592Qe c51592Qe) {
        super(c51592Qe, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "isM4ThreadList", "moreThreadsItem", "publisher"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c51592Qe;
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
