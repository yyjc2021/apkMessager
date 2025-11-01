package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quickpromotion.plugins.threadviewmsys.banner.ThreadViewMsysQpBanner;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LCE implements OTw {
    public final /* synthetic */ ThreadViewMsysQpBanner A00;

    public LCE(ThreadViewMsysQpBanner threadViewMsysQpBanner) {
        this.A00 = threadViewMsysQpBanner;
    }

    @Override // p000X.OTw
    public final void DFw(InterstitialTrigger interstitialTrigger, Integer num, Map map) {
        ListenableFuture listenableFutureA00;
        C18P.A1I(interstitialTrigger, num);
        ThreadViewMsysQpBanner threadViewMsysQpBanner = this.A00;
        LC1 lc1 = threadViewMsysQpBanner.A02;
        if (lc1 == null) {
            listenableFutureA00 = C1FJ.A01;
            C24750yX.A0C(listenableFutureA00);
        } else {
            C171527zV c171527zV = (C171527zV) C273418w.A0D(threadViewMsysQpBanner.A0A);
            FbUserSession fbUserSession = threadViewMsysQpBanner.A05;
            Context context = threadViewMsysQpBanner.A04;
            InterstitialTriggerContext interstitialTriggerContext = threadViewMsysQpBanner.A00;
            ThreadKey threadKey = threadViewMsysQpBanner.A0C;
            ThreadSummary threadSummary = threadViewMsysQpBanner.A01;
            InterstitialTriggerContext interstitialTriggerContextA00 = c171527zV.A00(context, fbUserSession, interstitialTriggerContext, threadKey, threadSummary, AbstractC171537zW.A00(context, fbUserSession, threadSummary, map));
            threadViewMsysQpBanner.A00 = interstitialTriggerContextA00;
            InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(interstitialTrigger, interstitialTriggerContextA00);
            C0M4 c0m4 = threadViewMsysQpBanner.A08.A00;
            if (C18N.A1X(C1CO.A09(c0m4), 36325446116071919L)) {
                C1I7 c1i7 = (C1I7) C273318u.A05(context, 67032);
                C1IT c1it = (C1IT) C272118f.A01(67028);
                c0m4.get();
                String strA00 = C464522p.A00(AbstractC55512dx.A00(C18N.A08(C1CO.A09(c0m4), 36606921092833292L)));
                c1i7.A05 = new L7R(threadViewMsysQpBanner, interstitialTrigger2, 19);
                c1i7.A03("ThreadViewQPSelect");
                c1i7.A02(strA00);
                listenableFutureA00 = C2AA.A00(new LGA(C50375OPl.A00, 5), c1it.A03(c1i7.A01(), C18M.A00(65)), C1E5.A01);
            } else {
                listenableFutureA00 = L7R.A00(ECH.A0p(threadViewMsysQpBanner.A09), threadViewMsysQpBanner, interstitialTrigger2, 20);
                C24750yX.A0F(listenableFutureA00);
            }
            C273418w.A0J(threadViewMsysQpBanner.A0B, new C28524DcE(4, lc1, num, threadViewMsysQpBanner, interstitialTrigger2), listenableFutureA00);
        }
        threadViewMsysQpBanner.A03 = listenableFutureA00;
    }
}
