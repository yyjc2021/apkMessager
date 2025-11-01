package p000X;

import android.content.Context;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.threadlistqp.MarketplaceThreadlistPromotionalBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class OBW implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceThreadlistPromotionalBannerImplementation$requestShowQP$1$1";
    public final /* synthetic */ MarketplaceThreadlistPromotionalBannerImplementation A00;
    public final /* synthetic */ AbstractC120575mF A01;

    public OBW(MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation, AbstractC120575mF abstractC120575mF) {
        this.A00 = marketplaceThreadlistPromotionalBannerImplementation;
        this.A01 = abstractC120575mF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QuickPromotionDefinition quickPromotionDefinitionA00;
        MarketplaceThreadlistPromotionalBannerImplementation marketplaceThreadlistPromotionalBannerImplementation = this.A00;
        AbstractC120575mF abstractC120575mF = this.A01;
        AbstractC272018e.A05(69398);
        Context context = marketplaceThreadlistPromotionalBannerImplementation.A00;
        if (abstractC120575mF == null || (quickPromotionDefinitionA00 = N63.A00(context, marketplaceThreadlistPromotionalBannerImplementation.A01, abstractC120575mF)) == null) {
            return;
        }
        marketplaceThreadlistPromotionalBannerImplementation.A08 = quickPromotionDefinitionA00;
        marketplaceThreadlistPromotionalBannerImplementation.A07 = abstractC120575mF;
        marketplaceThreadlistPromotionalBannerImplementation.A05.CrY("MARKETPLACE_THREAD_LIST_PROMOTIONAL_BANNER", null, false);
    }
}
