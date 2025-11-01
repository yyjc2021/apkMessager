package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBs */
/* loaded from: classes7.dex */
public final class C32338FBs extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        InterstitialTriggerContext interstitialTriggerContextA0R = ECK.A0R(interstitialTrigger, contextualFilter);
        return (interstitialTriggerContextA0R == null || (str = contextualFilter._value) == null || str.length() == 0 || ECK.A1Z(interstitialTriggerContextA0R, AbstractC165597oP.A00(622)) != ECJ.A1b(contextualFilter)) ? false : true;
    }
}
