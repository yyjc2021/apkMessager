package p000X;

import java.util.BitSet;

/* renamed from: X.6rO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145866rO extends AbstractC88894Cm {
    public C41681s6 A00;
    public C145846rM A01;
    public final BitSet A02;
    public final String[] A03;

    public C145866rO(C41681s6 c41681s6, C145846rM c145846rM) {
        super(c145846rM, c41681s6, 0, 0);
        this.A03 = new String[]{"capabilities", "colorScheme", "fbUserSession", "fragmentManager", "metadata", "otherThreadParticipants", "otherUserId", "otherUserShortName", "shouldCenterTitle", "threadKey", "threadTileViewData", "threadViewSource", "tintColor", "titleBarButtonListener", "upButtonConfig", "upListener"};
        BitSet bitSet = new BitSet(16);
        this.A02 = bitSet;
        this.A01 = c145846rM;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 16);
        C18Q.A0O(this);
        return this.A01;
    }
}
