package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9Td */
/* loaded from: classes5.dex */
public final class C197549Td extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        int i = Integer.parseInt(contextualFilter._value);
        return C24750yX.areEqual(String.valueOf((interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) ? null : interstitialTriggerContext.A00(AbstractC93724aA.A00(14))), C24750yX.A03(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC121675o9.CAN_REQUEST : EnumC121675o9.OUTGOING_REQUEST : EnumC121675o9.INCOMING_REQUEST : EnumC121675o9.ARE_FRIENDS : EnumC121675o9.CANNOT_REQUEST));
    }
}
