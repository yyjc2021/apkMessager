package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCS extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65824);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return ((FbNetworkManager) C273418w.A0D(this.A00)).A0Q() == ECJ.A1b(contextualFilter);
    }
}
