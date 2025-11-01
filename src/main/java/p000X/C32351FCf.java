package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCf */
/* loaded from: classes7.dex */
public final class C32351FCf extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65824);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return FbNetworkManager.A07(this.A00.A00) == ECJ.A1b(contextualFilter);
    }
}
