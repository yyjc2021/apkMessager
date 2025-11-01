package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class FBT extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        List list;
        C24750yX.A0G(quickPromotionDefinition, 0);
        if (interstitialTrigger == null || quickPromotionDefinition.socialContext == null) {
            return false;
        }
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
        String strA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("target_user_id") : null;
        QuickPromotionDefinition.SocialContext socialContext = quickPromotionDefinition.socialContext;
        if (socialContext == null || (list = socialContext.friendIds) == null) {
            list = C17700kr.A00;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (C24750yX.areEqual(it.next(), strA00)) {
                return true;
            }
        }
        return false;
    }
}
