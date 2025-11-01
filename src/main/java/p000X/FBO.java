package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBO extends AbstractC1519779e {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0026  */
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
            boolean zEquals = interstitialTriggerContext.A00("thread_type").equals("BROADCAST_CHANNEL");
            boolean zA1Z = ECK.A1Z(interstitialTriggerContext, AbstractC165597oP.A00(749));
            if (zEquals) {
                z = true;
                if (!zA1Z) {
                }
            }
        }
        return z == ECJ.A1b(contextualFilter);
    }
}
