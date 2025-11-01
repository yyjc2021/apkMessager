package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import java.util.Map;

/* loaded from: classes9.dex */
public final class ODY implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewOnDemandBannerImplementation$triggerHandler$1$1";
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A01;
    public final /* synthetic */ Map A02;

    public ODY(InterstitialTrigger interstitialTrigger, ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation, Map map) {
        this.A01 = threadViewOnDemandBannerImplementation;
        this.A02 = map;
        this.A00 = interstitialTrigger;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A01;
        FbUserSession fbUserSession = threadViewOnDemandBannerImplementation.A03;
        InterstitialTrigger interstitialTrigger = this.A00;
        C273418w.A07(threadViewOnDemandBannerImplementation.A04).A00();
        LC1 lc1 = ThreadViewOnDemandBannerImplementation.A0E;
        if (lc1 != null) {
            ThreadSummary threadSummary = ThreadViewOnDemandBannerImplementation.A0D;
            Long lValueOf = null;
            String strA0g = (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) ? null : C18O.A0g(threadKey2);
            String strA00 = ThreadViewOnDemandBannerImplementation.A00(threadSummary);
            ThreadSummary threadSummary2 = ThreadViewOnDemandBannerImplementation.A0D;
            if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                lValueOf = Long.valueOf(threadKey.A0w());
            }
            NyP nyP = new NyP(strA0g, strA00, String.valueOf(lValueOf));
            OnDemandControllerManager.A00(interstitialTrigger, nyP, (OnDemandControllerManager) AbstractC29061Hl.A06(fbUserSession, 131950), new NyU(fbUserSession, threadViewOnDemandBannerImplementation, ThreadViewOnDemandBannerImplementation.A0D, lc1, nyP), EnumC46596MHe.A05);
        }
    }
}
