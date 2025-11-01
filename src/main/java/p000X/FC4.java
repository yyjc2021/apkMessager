package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes7.dex */
public final class FC4 extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        ImmutableMap immutableMap;
        String strA1A;
        C24750yX.A0G(contextualFilter, 1);
        return (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null || (immutableMap = interstitialTriggerContext.A00) == null || (strA1A = AbstractC165607oQ.A1A(immutableMap, "thread_has_exchanged_messages")) == null || Boolean.parseBoolean(strA1A) != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
