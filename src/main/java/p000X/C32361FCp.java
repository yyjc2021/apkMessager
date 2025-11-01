package p000X;

import android.net.Uri;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCp */
/* loaded from: classes7.dex */
public final class C32361FCp extends AbstractC1519779e {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String strA00;
        int i;
        C24750yX.A0G(quickPromotionDefinition, 0);
        if (interstitialTrigger == null || interstitialTrigger.A01 == null || (strA00 = AbstractC47352Mgg.A00(interstitialTrigger, quickPromotionDefinition._promotionId)) == null || strA00.length() == 0) {
            return false;
        }
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC121185nL.A06, Uri.encode(strA00));
        C0M4 c0m4 = this.A01.A00;
        long jA07 = AbstractC93734aB.A07(C273418w.A00(this.A00) - C18O.A06(C18N.A0R(c0m4), c28051CdA0K));
        int iAtr = C18N.A0R(c0m4).Atr(AbstractC121185nL.A01(strA00), 0);
        if (iAtr != 0) {
            if (iAtr != 1) {
                i = 259200;
                if (iAtr != 2) {
                    i = 604800;
                }
            } else {
                i = 86400;
            }
            if (jA07 < i) {
                return false;
            }
        }
        return true;
    }
}
