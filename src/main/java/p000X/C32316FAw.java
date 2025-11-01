package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FAw */
/* loaded from: classes7.dex */
public final class C32316FAw extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        C24750yX.A0G(contextualFilter, 1);
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger != null ? interstitialTrigger.A01 : null;
        if (interstitialTriggerContext != null && (str = contextualFilter._value) != null && str.length() != 0) {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ECJ.A0A(this.A00);
            if (C24750yX.areEqual(interstitialTriggerContext.A00("target_user_id"), fbUserSessionImpl.A04 ? null : fbUserSessionImpl.A00) == ECJ.A1b(contextualFilter)) {
                return true;
            }
        }
        return false;
    }
}
