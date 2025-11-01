package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FAv */
/* loaded from: classes7.dex */
public final class C32315FAv extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            try {
                int i = Integer.parseInt(contextualFilter._value);
                if ("GROUP".equals(interstitialTriggerContext.A00("thread_type"))) {
                    ThreadKey threadKeyA0M = ECH.A0M(interstitialTriggerContext.A00("thread_id"));
                    InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
                    ThreadSummary threadSummaryA0p = ECF.A0p(threadKeyA0M, AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 16671));
                    if (threadSummaryA0p != null && threadSummaryA0p.A1B.size() <= i) {
                        return true;
                    }
                }
                return false;
            } catch (NullPointerException | NumberFormatException unused) {
            }
        }
        return false;
    }
}
