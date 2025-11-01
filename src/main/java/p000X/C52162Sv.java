package p000X;

import java.util.BitSet;

/* renamed from: X.2Sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52162Sv extends AbstractC88894Cm {
    public C41681s6 A00;
    public C52152Su A01;
    public final BitSet A02;
    public final String[] A03;

    public C52162Sv(C41681s6 c41681s6, C52152Su c52152Su) {
        super(c52152Su, c41681s6, 0, 0);
        this.A03 = new String[]{"activeNowListener", "fbUserSession", "impressionTracker", "inboxTrayEventLogger", "item", "migColorScheme", "montageListener"};
        BitSet bitSet = new BitSet(7);
        this.A02 = bitSet;
        this.A01 = c52152Su;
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
