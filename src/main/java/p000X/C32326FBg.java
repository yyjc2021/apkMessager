package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBg */
/* loaded from: classes7.dex */
public final class C32326FBg extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        return (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null || ECK.A1Z(interstitialTriggerContext, "can_other_user_be_invited_to_messenger_kids_in_thread") != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
