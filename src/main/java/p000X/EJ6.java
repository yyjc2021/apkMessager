package p000X;

import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EJ6 extends AbstractC88894Cm {
    public C41681s6 A00;
    public EJ5 A01;
    public final BitSet A02;
    public final String[] A03;

    public EJ6(C41681s6 c41681s6, EJ5 ej5) {
        super(ej5, c41681s6, 0, 0);
        String[] strArr = new String[33];
        System.arraycopy(new String[]{"scrollToTopObservable", "sectionWidth", "selectedTab", "tabs", "tilePadding", "trendingCommunitiesAndChannelsData"}, C18O.A1X(new String[]{"activeEntities", "activeNowListener", "activeNowLoaderState", "colorScheme", "contactsTabLoaderConfig", "fbUserSession", "focusedStoryIndex", "fragmentManager", "highlightsContentListener", "highlightsFeedContentResult", "highlightsPymkData", "highlightsTabFeedLoaderState", "impressionTracker", "lifeEventsListener", "lifeEventsLoaderState", "lifeEventsResult", "lifecycleOwner", "montageListItem", "montageListener", "montageLoaderState", "onScrollListener", "previewForBucket", "recommendedPublicChannelsListener", "recommendedPublicChannelsResult", "recyclerCollectionEventsController", "recyclerConfiguration", "refreshListener"}, strArr) ? 1 : 0, strArr, 27, 6);
        this.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(33);
        this.A02 = bitSetA1D;
        this.A01 = ej5;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 33);
        return this.A01;
    }
}
