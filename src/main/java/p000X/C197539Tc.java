package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9Tc */
/* loaded from: classes5.dex */
public final class C197539Tc extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        String str;
        C24750yX.A0G(contextualFilter, 1);
        boolean z = Boolean.parseBoolean(contextualFilter._value);
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("MessengerSmallGroupFriendingFilterPredicate", 616637139);
        interfaceC09250JqACl.A8c("filter_value", String.valueOf(z));
        boolean z2 = false;
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            if (z) {
                String strA00 = interstitialTriggerContext.A00("friending_sender_target_user_id");
                String strA002 = interstitialTriggerContext.A00("friending_sender_target_user_full_name");
                if (strA00.length() > 0 && strA002.length() > 0) {
                    z2 = true;
                }
                str = "senderTargetNotEmpty";
            } else {
                String strA003 = interstitialTriggerContext.A00("friending_receiver_target_user_id");
                String strA004 = interstitialTriggerContext.A00("friending_receiver_target_user_full_name");
                if (strA003.length() > 0 && strA004.length() > 0) {
                    z2 = true;
                }
                str = "receiverTargetNotEmpty";
            }
            interfaceC09250JqACl.A8c(str, String.valueOf(z2));
            interfaceC09250JqACl.report();
        }
        return z2;
    }
}
