package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.FAt */
/* loaded from: classes7.dex */
public final class C32313FAt extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        Capabilities capabilities;
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            try {
                ThreadKey threadKeyA0A = AbstractC76803hP.A0A(interstitialTriggerContext.A00("target_user_id"), interstitialTriggerContext.A00("user_id"));
                InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
                ThreadSummary threadSummaryA0p = ECF.A0p(threadKeyA0A, AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 16671));
                if (threadSummaryA0p != null && (capabilities = threadSummaryA0p.A13) != null) {
                    boolean zA00 = capabilities.A00(200);
                    if (Boolean.valueOf(zA00) != null) {
                        return zA00;
                    }
                }
            } catch (NullPointerException | NumberFormatException unused) {
            }
        }
        return false;
    }
}
