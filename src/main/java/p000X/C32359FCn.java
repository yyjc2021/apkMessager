package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCn */
/* loaded from: classes7.dex */
public final class C32359FCn extends AbstractC1519779e {
    public final C273418w A00 = ECF.A0c();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean zA04;
        C24750yX.A0G(contextualFilter, 1);
        try {
            zA04 = C0Nt.A04(((C45661za) C273418w.A0D(this.A00)).A01, "com.tencent.mm");
        } catch (RuntimeException unused) {
            zA04 = false;
        }
        return ECJ.A1b(contextualFilter) == zA04;
    }
}
