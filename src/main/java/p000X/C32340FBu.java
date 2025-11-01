package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBu */
/* loaded from: classes7.dex */
public final class C32340FBu extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        if (interstitialTriggerContextA0R != null && (str = contextualFilter._value) != null && str.length() != 0) {
            try {
                if (Integer.parseInt(interstitialTriggerContextA0R.A00(AbstractC165597oP.A00(421))) == Integer.parseInt(contextualFilter._value)) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }
}
