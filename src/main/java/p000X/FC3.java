package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FC3 extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        return (interstitialTriggerContextA0R == null || (str = contextualFilter._value) == null || str.length() == 0 || ECK.A1Z(interstitialTriggerContextA0R, "ai_characters_creator_eligible_for_profile_creation") != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
