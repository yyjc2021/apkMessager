package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FC1 extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        return (interstitialTriggerContextA0R == null || (str = contextualFilter._value) == null || str.length() == 0 || C24750yX.areEqual(interstitialTriggerContextA0R.A00("ai_characters_creator_fbid"), interstitialTriggerContextA0R.A00("user_id")) != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
