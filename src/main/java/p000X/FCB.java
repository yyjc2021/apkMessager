package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCB extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65777);

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return contextualFilter._value.length() != 0 && ((L77) C273418w.A0D(this.A00)).A0B() == ECJ.A1b(contextualFilter);
    }
}
