package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCV extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(131236);

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        C24750yX.A0G(contextualFilter, 1);
        int iIntValue = ((C99214kJ) C273418w.A0D(this.A00)).A02(C0RG.A0C, false).A01.intValue();
        if (iIntValue != 0) {
            z = iIntValue == 2;
        }
        return z == ECJ.A1b(contextualFilter);
    }
}
