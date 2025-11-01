package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.quickpromotion.plugins.threadview.banner.ThreadViewServerQpBanner;
import java.util.Map;
import java.util.concurrent.Future;

/* renamed from: X.LBt */
/* loaded from: classes9.dex */
public final class C44912LBt implements OTw {
    public final /* synthetic */ ThreadViewServerQpBanner A00;

    public C44912LBt(ThreadViewServerQpBanner threadViewServerQpBanner) {
        this.A00 = threadViewServerQpBanner;
    }

    @Override // p000X.OTw
    public final void DFw(InterstitialTrigger interstitialTrigger, Integer num, Map map) {
        C18P.A1I(interstitialTrigger, num);
        ThreadViewServerQpBanner threadViewServerQpBanner = this.A00;
        Future future = threadViewServerQpBanner.A03;
        if (future == null || future.isDone()) {
            threadViewServerQpBanner.A03 = ECH.A18(threadViewServerQpBanner.A08).submit(new LCR(interstitialTrigger, threadViewServerQpBanner, num, map));
        }
    }
}
