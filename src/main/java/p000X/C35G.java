package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Map;

/* renamed from: X.35G */
/* loaded from: classes2.dex */
public final class C35G extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value == null) {
            throw AnonymousClass001.A0O();
        }
        if (interstitialTrigger != null) {
            try {
                InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                if (interstitialTriggerContext != null) {
                    if (C2M9.valueOf(interstitialTriggerContext.A00("thread_type")) == C2M9.valueOf(contextualFilter._value)) {
                        return true;
                    }
                }
            } catch (IllegalArgumentException e) {
                Map map = C08O.A03;
                C18960nH.A0S(AbstractC069208n.A01(C35G.class), e, "Failed to get type of thread");
                return false;
            }
        }
        return false;
    }
}
