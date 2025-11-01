package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class NyT implements InterfaceC55701Rn2 {
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A00;
    public final /* synthetic */ LC1 A01;
    public final /* synthetic */ InterfaceC90164Io A02;

    public NyT(ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation, LC1 lc1, InterfaceC90164Io interfaceC90164Io) {
        this.A00 = threadViewOnDemandBannerImplementation;
        this.A02 = interfaceC90164Io;
        this.A01 = lc1;
    }

    @Override // p000X.InterfaceC55701Rn2
    public void BuM(QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        String str2;
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A00;
        if (threadViewOnDemandBannerImplementation.A01 && quickPromotionDefinition != null && C18N.A1X(this.A02, 36320176190406707L)) {
            LC1 lc1 = this.A01;
            HTL htl = (HTL) C273418w.A0D(threadViewOnDemandBannerImplementation.A04);
            Context context = threadViewOnDemandBannerImplementation.A02;
            FbUserSession fbUserSession = threadViewOnDemandBannerImplementation.A03;
            QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition.A05();
            InterstitialTrigger interstitialTrigger = ThreadViewOnDemandBannerImplementation.A07;
            if (interstitialTrigger != null) {
                NM5 nm5A1H = htl.A1H(context, fbUserSession, interstitialTrigger, creativeA05, quickPromotionDefinition, "11298");
                C27294Cs9 c27294Cs9 = null;
                C27294Cs9 c27294Cs92 = null;
                C2N6.A07(lc1, "updateHandler");
                String str3 = quickPromotionDefinition.title;
                String str4 = quickPromotionDefinition.content;
                QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinition.imageParams;
                String str5 = imageParameters != null ? imageParameters.uri : null;
                C49619Nra c49619Nra = new C49619Nra(0, threadViewOnDemandBannerImplementation, lc1, nm5A1H);
                QuickPromotionDefinition.Action action = quickPromotionDefinition.primaryAction;
                if (action != null && (str2 = action.title) != null && str2.length() != 0) {
                    c27294Cs92 = new C27294Cs9(new ViewOnClickListenerC48817NbU(8, lc1, nm5A1H, threadViewOnDemandBannerImplementation), MFO.SECONDARY, str2);
                }
                QuickPromotionDefinition.Action action2 = quickPromotionDefinition.secondaryAction;
                if (action2 != null && (str = action2.title) != null && str.length() != 0) {
                    c27294Cs9 = new C27294Cs9(new ViewOnClickListenerC48817NbU(9, lc1, nm5A1H, threadViewOnDemandBannerImplementation), MFO.SECONDARY, str);
                }
                if ((!ThreadViewOnDemandBannerImplementation.A06.equals(quickPromotionDefinition._promotionId)) && !ThreadViewOnDemandBannerImplementation.A09) {
                    C24750yX.A0F(nm5A1H);
                    AbstractC47222MeV.A00(null, nm5A1H);
                }
                ThreadViewOnDemandBannerImplementation.A06 = quickPromotionDefinition._promotionId;
                InterstitialTrigger interstitialTrigger2 = ThreadViewOnDemandBannerImplementation.A07;
                if (interstitialTrigger2 != null) {
                    ThreadViewOnDemandBannerImplementation.A08 = interstitialTrigger2.A01;
                    ThreadViewOnDemandBannerImplementation.A09 = true;
                    lc1.A01(new C6Y8(c49619Nra, lc1, c27294Cs9, c27294Cs92, null, null, str4, str5, str3));
                    return;
                }
            }
            C24750yX.A0O("interstitialTrigger");
            throw C0RU.createAndThrow();
        }
    }
}
