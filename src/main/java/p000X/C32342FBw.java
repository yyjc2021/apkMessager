package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBw */
/* loaded from: classes7.dex */
public final class C32342FBw extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        String str;
        C24750yX.A0G(contextualFilter, 1);
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null || (str = contextualFilter._value) == null || str.length() == 0) {
            return false;
        }
        return ECK.A1Z(interstitialTriggerContext, "thread_is_bumped");
    }
}
