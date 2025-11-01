package p000X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;

/* loaded from: classes7.dex */
public final class GvG implements HO7 {
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A00;

    public GvG(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        this.A00 = advancedSafeBrowsingUrlSyncHandler;
    }

    @Override // p000X.HO7
    public void CQT(boolean z) {
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.A00;
        C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler.A07;
        c93804aI.A02("ruleset_processing_succeeded", z ? 1 : 0);
        c93804aI.A01("end_processing_ruleset");
        c93804aI.A04(z);
        if (z) {
            return;
        }
        AdvancedSafeBrowsingUrlSyncHandler.A09(advancedSafeBrowsingUrlSyncHandler, AnonymousClass001.A0P("Failed to update rulesets"), 970334098);
    }
}
