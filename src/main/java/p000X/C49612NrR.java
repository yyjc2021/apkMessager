package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import java.util.Map;
import java.util.concurrent.Future;

/* renamed from: X.NrR */
/* loaded from: classes9.dex */
public final class C49612NrR implements OTw {
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A00;

    public C49612NrR(ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation) {
        this.A00 = threadViewOnDemandBannerImplementation;
    }

    @Override // p000X.OTw
    public final void DFw(InterstitialTrigger interstitialTrigger, Integer num, Map map) {
        C18P.A1I(interstitialTrigger, num);
        if (num != C0RG.A05) {
            ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A00;
            Future future = threadViewOnDemandBannerImplementation.A00;
            if (future == null || future.isDone()) {
                threadViewOnDemandBannerImplementation.A00 = ECH.A18(threadViewOnDemandBannerImplementation.A05).submit(new ODY(interstitialTrigger, threadViewOnDemandBannerImplementation, map));
                return;
            }
            return;
        }
        LC1 lc1 = ThreadViewOnDemandBannerImplementation.A0E;
        if (lc1 == null || map == null) {
            return;
        }
        NyP nyP = new NyP(AnonymousClass001.A0c("communityId", map), AnonymousClass001.A0c("groupId", map), AnonymousClass001.A0c("threadId", map));
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation2 = this.A00;
        FbUserSession fbUserSession = threadViewOnDemandBannerImplementation2.A03;
        ThreadSummary threadSummary = ThreadViewOnDemandBannerImplementation.A0D;
        OnDemandControllerManager.A00(interstitialTrigger, nyP, (OnDemandControllerManager) AbstractC29061Hl.A06(fbUserSession, 131950), new NyU(fbUserSession, threadViewOnDemandBannerImplementation2, threadSummary, lc1, nyP), EnumC46596MHe.A05);
    }
}
