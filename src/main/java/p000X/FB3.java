package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class FB3 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) {
            return false;
        }
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552));
        C33794Fvp c33794Fvp = (C33794Fvp) C273418w.A0D(this.A01);
        C24750yX.A0G(fbUserSessionA08, 0);
        C273418w.A0G(((C30403ELm) C273418w.A0D(c33794Fvp.A00)).A00);
        if (!C182508iO.A00(fbUserSessionA08) || !C24750yX.areEqual(interstitialTriggerContext.A00("thread_type"), "ONE_TO_ONE")) {
            return false;
        }
        User userA00 = ((C48332Ba) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA08, 65744)).A00(C18N.A0a(interstitialTriggerContext.A00("target_user_id")));
        return userA00 != null && userA00.A0X == C1CR.A05 && C24750yX.areEqual(interstitialTriggerContext.A00("is_optimistic_thread"), "true");
    }
}
