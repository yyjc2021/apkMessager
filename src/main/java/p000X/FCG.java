package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCG extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(114690);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return !((C05E) C273418w.A0D(this.A00)).A09(C0RG.A00, Long.parseLong(contextualFilter._value) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
    }
}
