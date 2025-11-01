package p000X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;

/* loaded from: classes7.dex */
public final class GvI implements HO7 {
    public final /* synthetic */ C92434Tx A00;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A01;
    public final /* synthetic */ HO8 A02;
    public final /* synthetic */ String A03;

    public GvI(C92434Tx c92434Tx, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, HO8 ho8, String str) {
        this.A01 = advancedSafeBrowsingUrlSyncHandler;
        this.A03 = str;
        this.A02 = ho8;
        this.A00 = c92434Tx;
    }

    @Override // p000X.HO7
    public void CQT(boolean z) {
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.A01;
        if (!z) {
            AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, this.A02, "Failed to update TEE DB for outdated rulesets");
            return;
        }
        String str = this.A03;
        AdvancedSafeBrowsingUrlSyncHandler.A02(this.A00, advancedSafeBrowsingUrlSyncHandler, this.A02, str);
    }
}
