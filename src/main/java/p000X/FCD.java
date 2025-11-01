package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCD extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65777);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return !((L77) C273418w.A0D(this.A00)).A09((String[]) contextualFilter.extraData.keySet().toArray(new String[0]));
    }
}
