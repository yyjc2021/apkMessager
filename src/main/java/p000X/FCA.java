package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.AbstractCollection;
import java.util.Collection;

/* loaded from: classes7.dex */
public final class FCA extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        if (interstitialTriggerContextA0R != null) {
            Collection collectionKeySet = interstitialTriggerContextA0R.A00.keySet();
            C24750yX.A0C(collectionKeySet);
            String strA00 = AbstractC165597oP.A00(741);
            if (((AbstractCollection) collectionKeySet).contains(strA00)) {
                try {
                    if (Float.parseFloat(interstitialTriggerContextA0R.A00(strA00)) >= Float.parseFloat(contextualFilter._value)) {
                        return true;
                    }
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("UserRankContextualFilterPredicate", "Failed to parse user rank or filter value as float", e);
                    return false;
                }
            }
        }
        return false;
    }
}
