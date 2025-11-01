package p000X;

import com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner.ChannelListServerPromotionBannerImplementation;

/* loaded from: classes9.dex */
public final class OBR implements Runnable {
    public static final String __redex_internal_original_name = "ChannelListServerPromotionBannerImplementation$requestShowQP$2$1";
    public final /* synthetic */ ChannelListServerPromotionBannerImplementation A00;
    public final /* synthetic */ AbstractC120575mF A01;

    public OBR(ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation, AbstractC120575mF abstractC120575mF) {
        this.A00 = channelListServerPromotionBannerImplementation;
        this.A01 = abstractC120575mF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChannelListServerPromotionBannerImplementation.A01(this.A00, this.A01);
    }
}
