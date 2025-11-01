package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCu */
/* loaded from: classes7.dex */
public final class C32366FCu extends AbstractC1519779e {
    public final C273418w A01 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        InterstitialTriggerContext interstitialTriggerContext;
        C24750yX.A0G(contextualFilter, 1);
        if (interstitialTrigger != null && (interstitialTriggerContext = interstitialTrigger.A01) != null) {
            String strA00 = C7V0.A00(C0RG.A0C);
            String strA002 = interstitialTriggerContext.A00("target_user_id");
            C0M4 c0m4 = this.A01.A00;
            int iA03 = ((C100884nR) c0m4.get()).A03(strA00, strA002);
            long jA00 = C273418w.A00(this.A00) - ((C100884nR) c0m4.get()).A04(strA00, strA002);
            if (iA03 > Integer.parseInt(contextualFilter._value) && jA00 < 180000) {
                return true;
            }
        }
        return false;
    }
}
