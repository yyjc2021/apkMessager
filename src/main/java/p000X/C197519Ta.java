package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9Ta */
/* loaded from: classes5.dex */
public final class C197519Ta extends AbstractC1519779e {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0024  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) {
            z = false;
        } else {
            boolean z2 = Boolean.parseBoolean(interstitialTriggerContext.A00("is_viewer_admin"));
            boolean z3 = Boolean.parseBoolean(interstitialTriggerContext.A00("thread_is_active"));
            if (z2) {
                z = true;
                if (!z3) {
                }
            }
        }
        return z == Boolean.parseBoolean(contextualFilter._value);
    }
}
