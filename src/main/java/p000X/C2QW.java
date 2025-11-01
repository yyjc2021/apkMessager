package p000X;

import java.util.BitSet;

/* renamed from: X.2QW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2QW extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2QU A01;
    public final BitSet A02;
    public final String[] A03;

    public C2QW(C41681s6 c41681s6, C2QU c2qu) {
        super(c2qu, c41681s6, 0, 0);
        this.A03 = new String[]{"activeNowListener", "disableInteractions", "fbUserSession", "fragmentManager", "impressionTracker", "inboxTrayEventLogger", "item", "lifecycleOwner", "migColorScheme", "montageHeaderListener", "publisher"};
        BitSet bitSet = new BitSet(11);
        this.A02 = bitSet;
        this.A01 = c2qu;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 11);
        C18Q.A0O(this);
        return this.A01;
    }
}
