package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistondemandpromotionbanner.ChannelListOnDemandPromotionBannerImplementation;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class NyS implements InterfaceC55701Rn2 {
    public final /* synthetic */ ChannelListOnDemandPromotionBannerImplementation A00;
    public final /* synthetic */ String A01;

    public NyS(ChannelListOnDemandPromotionBannerImplementation channelListOnDemandPromotionBannerImplementation, String str) {
        this.A00 = channelListOnDemandPromotionBannerImplementation;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC55701Rn2
    public void BuM(QuickPromotionDefinition quickPromotionDefinition) {
        Long lA0c;
        if (quickPromotionDefinition != null) {
            ChannelListOnDemandPromotionBannerImplementation.A07 = quickPromotionDefinition;
            ChannelListOnDemandPromotionBannerImplementation channelListOnDemandPromotionBannerImplementation = this.A00;
            channelListOnDemandPromotionBannerImplementation.A02.CrY("cm_channel_list_on_demand_banner", null, false);
            String str = this.A01;
            Long lA0c2 = str != null ? C18O.A0c(str) : null;
            String str2 = quickPromotionDefinition._promotionId;
            if (str2 == null || (lA0c = C18O.A0c(str2)) == null) {
                return;
            }
            C48254My6 c48254My6 = (C48254My6) AbstractC272018e.A05(131659);
            FbUserSession fbUserSession = channelListOnDemandPromotionBannerImplementation.A01;
            long jLongValue = lA0c.longValue();
            if (lA0c2 != null) {
                c48254My6.A00(fbUserSession, 0L, jLongValue, lA0c2.longValue());
            }
        }
    }
}
