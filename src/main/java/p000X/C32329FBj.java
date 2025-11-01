package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBj */
/* loaded from: classes7.dex */
public final class C32329FBj extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        String str = contextualFilter._value;
        if (str.length() != 0 && interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            int i = Integer.parseInt(str);
            String strA00 = interstitialTriggerContext.A00("mk_other_inviter_invite_days_since");
            if (strA00.length() > 0 && Integer.parseInt(strA00) >= i) {
                return true;
            }
        }
        return false;
    }
}
