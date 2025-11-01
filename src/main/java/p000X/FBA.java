package p000X;

import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBA extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value.length() != 0 && ((C48202Ak) C273418w.A0D(this.A01)).A01()) {
            if (AnonymousClass001.A1N(((BubblesSettingsManager) C273418w.A0D(this.A02)).A00()) == ECJ.A1b(contextualFilter)) {
                return true;
            }
        }
        return false;
    }
}
