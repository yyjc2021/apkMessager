package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCt */
/* loaded from: classes7.dex */
public final class C32365FCt extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(131236);
    public final C273418w A01 = C273318u.A00(99047);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0027  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean zA05;
        C24750yX.A0G(contextualFilter, 1);
        C273418w.A0G(this.A01);
        boolean z = GHI.A01;
        C99214kJ c99214kJ = (C99214kJ) C273418w.A0D(this.A00);
        if (z) {
            C112915Rb c112915RbA02 = c99214kJ.A02(C0RG.A0C, false);
            Integer num = c112915RbA02.A01;
            Integer num2 = C0RG.A0N;
            if (num == num2) {
                Integer num3 = c112915RbA02.A00;
                zA05 = true;
                if (num3 != num2) {
                    zA05 = false;
                }
            }
        } else {
            zA05 = c99214kJ.A05();
        }
        return zA05 == ECJ.A1b(contextualFilter);
    }
}
