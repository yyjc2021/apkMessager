package p000X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;

/* loaded from: classes7.dex */
public final class GvH implements HO7 {
    public final /* synthetic */ HO7 A00;
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A01;

    public GvH(HO7 ho7, AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler) {
        this.A00 = ho7;
        this.A01 = advancedSafeBrowsingUrlSyncHandler;
    }

    @Override // p000X.HO7
    public void CQT(boolean z) {
        HO7 ho7 = this.A00;
        if (ho7 != null) {
            ho7.CQT(z);
        }
        if (z) {
            return;
        }
        AdvancedSafeBrowsingUrlSyncHandler.A09(this.A01, AnonymousClass001.A0P("Failed to update rulesets"), 970327380);
    }
}
