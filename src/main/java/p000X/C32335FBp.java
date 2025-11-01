package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBp */
/* loaded from: classes7.dex */
public final class C32335FBp extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        if (interstitialTrigger != null) {
            InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
            if (Boolean.parseBoolean(interstitialTriggerContext != null ? interstitialTriggerContext.A00("is_canonical_thread_with_mk_account") : null) == ECJ.A1b(contextualFilter)) {
                return true;
            }
        }
        return false;
    }
}
