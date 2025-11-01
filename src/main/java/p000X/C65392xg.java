package p000X;

import java.util.BitSet;

/* renamed from: X.2xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65392xg extends AbstractC88894Cm {
    public C41681s6 A00;
    public C77373ia A01;
    public final BitSet A02;
    public final String[] A03;

    public C65392xg(C41681s6 c41681s6, C77373ia c77373ia) {
        super(c77373ia, c41681s6, 0, 0);
        this.A03 = new String[]{"addMetaAiFab", "appBarEnabled", "colorScheme", "communityType", "fbUserSession", "folderName", "foldersEmptyStateConfig", "foldersSectionListener", "fragmentManager", "impressionTracker", "inboxItemViewBinder", "inboxUnitItems", "isProfileImageClickable", "loadingCallbacks", "metaAiFabConfig", "onScrollListener", "publisher", "upListener", "visibleCallbacks"};
        BitSet bitSet = new BitSet(19);
        this.A02 = bitSet;
        this.A01 = c77373ia;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 19);
        C18Q.A0O(this);
        return this.A01;
    }
}
