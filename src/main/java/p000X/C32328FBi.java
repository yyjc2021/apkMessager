package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBi */
/* loaded from: classes7.dex */
public final class C32328FBi extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        return (interstitialTriggerContextA0R != null ? ECK.A1Z(interstitialTriggerContextA0R, "can_viewer_only_activated_kid_account_connect_to_other_user_only_kid_account") : false) == ECJ.A1b(contextualFilter);
    }
}
