package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBb */
/* loaded from: classes7.dex */
public final class C32321FBb extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        return (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null || ECK.A1Z(interstitialTriggerContext, "thread_is_upgraded_community_joined") != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
