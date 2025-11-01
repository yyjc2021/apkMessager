package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FBf */
/* loaded from: classes7.dex */
public final class C32325FBf extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        String queryParameter;
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            String strA00 = interstitialTriggerContext.A00("deeplink_url");
            if (AbstractC93744aC.A0r(strA00).length() > 0 && (queryParameter = AbstractC93734aB.A0F(strA00).getQueryParameter("entry_point")) != null && queryParameter.equalsIgnoreCase("comment_private_reply:message_button_trigger_qp")) {
                return true;
            }
        }
        return false;
    }
}
