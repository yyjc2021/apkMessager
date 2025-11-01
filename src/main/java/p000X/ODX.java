package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation;

/* loaded from: classes9.dex */
public final class ODX implements Runnable {
    public static final String __redex_internal_original_name = "ChannelListServerPromotionBannerImplementation$requestShowQP$2";
    public final /* synthetic */ C1CI A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ ChannelListServerPromotionBannerImplementation A02;

    public ODX(C1CI c1ci, C273418w c273418w, ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation) {
        this.A02 = channelListServerPromotionBannerImplementation;
        this.A00 = c1ci;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation = this.A02;
        FbUserSession fbUserSession = channelListServerPromotionBannerImplementation.A01;
        InterstitialTrigger interstitialTrigger = channelListServerPromotionBannerImplementation.A03;
        if (interstitialTrigger == null) {
            C24750yX.A0O("interstitialTrigger");
            throw C0RU.createAndThrow();
        }
        this.A00.A06(new OBR(channelListServerPromotionBannerImplementation, AbstractC47187Mdv.A00(fbUserSession, (C58342jQ) C273418w.A0D(this.A01), interstitialTrigger)));
    }
}
