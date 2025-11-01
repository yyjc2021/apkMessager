package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FC7 extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        C24750yX.A0G(contextualFilter, 1);
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger != null ? interstitialTrigger.A01 : null;
        if (interstitialTriggerContext == null || (str = contextualFilter._value) == null || str.length() == 0) {
            return false;
        }
        return AbstractC18130li.A0V(interstitialTriggerContext.A00("mib_entry_point"), contextualFilter._value, false);
    }
}
