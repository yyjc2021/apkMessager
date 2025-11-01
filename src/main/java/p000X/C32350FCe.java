package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCe */
/* loaded from: classes7.dex */
public final class C32350FCe extends AbstractC1519779e {
    public final C273418w A00 = C273318u.A00(98703);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value.length() != 0) {
            C34402GPq c34402GPq = (C34402GPq) C273418w.A0D(this.A00);
            C1BN.A0A();
            C28061Ce c28061CeA00 = C34402GPq.A00(c34402GPq, C34402GPq.A0A, "readHasOptedOutValue");
            if (ECJ.A1b(contextualFilter) == (c28061CeA00 != null ? C273418w.A0B(c34402GPq.A00).Ac7(c28061CeA00, false) : false)) {
                return true;
            }
        }
        return false;
    }
}
