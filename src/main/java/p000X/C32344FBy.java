package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBy */
/* loaded from: classes7.dex */
public final class C32344FBy extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        String str = contextualFilter._value;
        return (str == null || str.length() == 0 || interstitialTriggerContextA0R == null || ECK.A1Z(interstitialTriggerContextA0R, "thread_is_ignored") != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
