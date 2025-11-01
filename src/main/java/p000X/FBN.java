package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBN extends AbstractC1519779e {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0049 A[PHI: r5
      0x0049: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:38:0x0046, B:31:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        boolean zEquals;
        long j;
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        if (AbstractC18180ln.A0e(contextualFilter._value) != null) {
            long jIntValue = r0.intValue() * 86400000;
            if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) {
                zEquals = false;
                if (interstitialTrigger == null) {
                    j = 0;
                    boolean zA1T = C18O.A1T((j > jIntValue ? 1 : (j == jIntValue ? 0 : -1)));
                    if (!zEquals && zA1T) {
                        return true;
                    }
                }
            } else {
                zEquals = interstitialTriggerContext.A00("thread_type").equals("BROADCAST_CHANNEL");
            }
            InterstitialTriggerContext interstitialTriggerContext2 = interstitialTrigger.A01;
            if (interstitialTriggerContext2 != null) {
                j = Long.parseLong(interstitialTriggerContext2.A00(AbstractC165597oP.A00(751)));
            }
            boolean zA1T2 = C18O.A1T((j > jIntValue ? 1 : (j == jIntValue ? 0 : -1)));
            if (!zEquals) {
            }
        }
        return false;
    }
}
