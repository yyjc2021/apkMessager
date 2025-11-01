package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation;

/* renamed from: X.OEj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50149OEj implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceThreadlistPromotionalBannerImplementation$requestShowQP$1";
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ MarketplaceThreadlistPromotionalBannerImplementation A03;

    public RunnableC50149OEj(InterstitialTrigger interstitialTrigger, C273418w c273418w, C273418w c273418w2, MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation) {
        this.A03 = marketplaceThreadlistPromotionalBannerImplementation;
        this.A00 = interstitialTrigger;
        this.A02 = c273418w;
        this.A01 = c273418w2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation = this.A03;
        InterfaceC58382jU interfaceC58382jUA0S = ((C58342jQ) C273418w.A0D(this.A02)).A0S(marketplaceThreadlistPromotionalBannerImplementation.A01, this.A00);
        C273418w.A07(this.A01).A06(new OBW(marketplaceThreadlistPromotionalBannerImplementation, (interfaceC58382jUA0S == null || !(interfaceC58382jUA0S instanceof C46397LzS)) ? null : (AbstractC120575mF) interfaceC58382jUA0S));
    }
}
