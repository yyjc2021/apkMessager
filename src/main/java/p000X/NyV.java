package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.marketingmessages.plugins.threadview.MarketingMessageOptInThreadViewOnDemandBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class NyV implements InterfaceC55701Rn2 {
    public final /* synthetic */ InterstitialTrigger A00;
    public final /* synthetic */ C47209MeI A01;
    public final /* synthetic */ MarketingMessageOptInThreadViewOnDemandBannerImplementation A02;
    public final /* synthetic */ LC1 A03;
    public final /* synthetic */ String A04;

    public NyV(InterstitialTrigger interstitialTrigger, C47209MeI c47209MeI, MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation, LC1 lc1, String str) {
        this.A02 = marketingMessageOptInThreadViewOnDemandBannerImplementation;
        this.A03 = lc1;
        this.A00 = interstitialTrigger;
        this.A04 = str;
        this.A01 = c47209MeI;
    }

    @Override // p000X.InterfaceC55701Rn2
    public void BuM(QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        String str2;
        MarketingMessageOptInThreadViewOnDemandBannerImplementation marketingMessageOptInThreadViewOnDemandBannerImplementation = this.A02;
        if (!marketingMessageOptInThreadViewOnDemandBannerImplementation.A03 || quickPromotionDefinition == null) {
            return;
        }
        LC1 lc1 = this.A03;
        InterstitialTrigger interstitialTrigger = this.A00;
        String str3 = this.A04;
        C47209MeI c47209MeI = this.A01;
        NM5 nm5A1H = AbstractC44812L6r.A0X().A1H(marketingMessageOptInThreadViewOnDemandBannerImplementation.A04, marketingMessageOptInThreadViewOnDemandBannerImplementation.A05, interstitialTrigger, quickPromotionDefinition.A05(), quickPromotionDefinition, "11298");
        C27294Cs9 c27294Cs9 = null;
        C27294Cs9 c27294Cs92 = null;
        C2N6.A07(lc1, "updateHandler");
        String str4 = quickPromotionDefinition.title;
        String str5 = quickPromotionDefinition.content;
        QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinition.imageParams;
        String str6 = imageParameters != null ? imageParameters.uri : null;
        C49619Nra c49619Nra = new C49619Nra(2, marketingMessageOptInThreadViewOnDemandBannerImplementation, lc1, nm5A1H);
        QuickPromotionDefinition.Action action = quickPromotionDefinition.primaryAction;
        if (action != null && (str2 = action.title) != null && str2.length() != 0) {
            c27294Cs92 = new C27294Cs9(new ViewOnClickListenerC34485GaI(c47209MeI, nm5A1H, lc1, marketingMessageOptInThreadViewOnDemandBannerImplementation, str3, 1), MFO.SECONDARY, str2);
        }
        QuickPromotionDefinition.Action action2 = quickPromotionDefinition.secondaryAction;
        if (action2 != null && (str = action2.title) != null && str.length() != 0) {
            c27294Cs9 = new C27294Cs9(new ViewOnClickListenerC48817NbU(13, lc1, nm5A1H, marketingMessageOptInThreadViewOnDemandBannerImplementation), MFO.SECONDARY, str);
        }
        if (!quickPromotionDefinition.equals(marketingMessageOptInThreadViewOnDemandBannerImplementation.A01) && !marketingMessageOptInThreadViewOnDemandBannerImplementation.A02) {
            C24750yX.A0F(nm5A1H);
            AbstractC47222MeV.A00(null, nm5A1H);
        }
        marketingMessageOptInThreadViewOnDemandBannerImplementation.A01 = quickPromotionDefinition;
        marketingMessageOptInThreadViewOnDemandBannerImplementation.A02 = true;
        lc1.A01(new C6Y8(c49619Nra, lc1, c27294Cs9, c27294Cs92, null, null, str5, str6, str4));
    }
}
