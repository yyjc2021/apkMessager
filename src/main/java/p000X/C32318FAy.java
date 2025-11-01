package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FAy */
/* loaded from: classes7.dex */
public final class C32318FAy extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0027  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(InterstitialTrigger interstitialTrigger, QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value.length() != 0) {
            if (ECJ.A1P(this.A00, 98399)) {
                boolean z = ((L77) C273418w.A0D(this.A01)).A0B();
                if (z == ECJ.A1b(contextualFilter)) {
                    return true;
                }
            }
        }
        return false;
    }
}
