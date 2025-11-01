package p000X;

import android.net.Uri;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCo */
/* loaded from: classes7.dex */
public final class C32360FCo extends AbstractC1519779e {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.AbstractC1519779e
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String strA00;
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        if (interstitialTrigger != null && interstitialTrigger.A01 != null && (strA00 = AbstractC47352Mgg.A00(interstitialTrigger, quickPromotionDefinition._promotionId)) != null && strA00.length() != 0) {
            if (C273418w.A00(this.A00) - C18O.A06(C273418w.A0B(this.A01), C18O.A0K(AbstractC121185nL.A06, Uri.encode(strA00))) >= ECK.A0B(contextualFilter)) {
                return zA0Q;
            }
        }
        return false;
    }
}
