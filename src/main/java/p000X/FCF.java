package p000X;

import android.content.pm.PackageManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCF extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(131194);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return !C0Nt.A04((PackageManager) C273418w.A0D(this.A00), contextualFilter._value);
    }
}
