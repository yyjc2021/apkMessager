package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FD0 extends AbstractC1519779e {
    public final C273418w A00;
    public final Context A01;
    public final String A02;

    public FD0() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A02 = (String) AbstractC165607oQ.A13(contextA00, 66274);
        this.A00 = C18N.A0L();
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(quickPromotionDefinition, 0);
        String str = this.A02;
        if (str != null) {
            String str2 = quickPromotionDefinition._promotionId;
            C28051Cd c28051Cd = AbstractC121185nL.A0C;
            C24750yX.A0G(str2, 1);
            if (!C273418w.A0B(this.A00).Ac7(C18O.A0K(c28051Cd.A06(str).A06("/has_seen_promotion_on_current_app_install/"), str2), false)) {
                return true;
            }
        }
        return false;
    }
}
