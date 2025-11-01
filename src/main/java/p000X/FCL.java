package p000X;

import android.net.Uri;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCL extends AbstractC1519779e {
    public final C273418w A00 = C18N.A0L();

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String strA00;
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        if (interstitialTrigger == null || interstitialTrigger.A01 == null || (strA00 = AbstractC47352Mgg.A00(interstitialTrigger, quickPromotionDefinition._promotionId)) == null || strA00.length() == 0 || C273418w.A0B(this.A00).Atr(C18O.A0K(AbstractC121185nL.A09, Uri.encode(strA00)), 0) >= Integer.parseInt(contextualFilter._value)) {
            return false;
        }
        return zA0Q;
    }
}
