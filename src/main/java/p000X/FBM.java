package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBM extends AbstractC1519779e {
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f A[PHI: r5
      0x003f: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:34:0x003c, B:27:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        boolean zEquals;
        long j;
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        int i = Integer.parseInt(contextualFilter._value);
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) {
            zEquals = false;
            if (interstitialTrigger == null) {
                j = 0;
            }
            return !zEquals && ECH.A1Z((j > ((long) i) ? 1 : (j == ((long) i) ? 0 : -1)));
        }
        zEquals = interstitialTriggerContext.A00("thread_type").equals("BROADCAST_CHANNEL");
        InterstitialTriggerContext interstitialTriggerContext2 = interstitialTrigger.A01;
        if (interstitialTriggerContext2 != null) {
            j = Long.parseLong(interstitialTriggerContext2.A00(AbstractC165597oP.A00(753)));
        }
        if (zEquals) {
        }
    }
}
