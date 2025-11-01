package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FB9 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        if (C273418w.A00(this.A01) >= ((C124825uC) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 98887)).A02(quickPromotionDefinition, EnumC124815uB.A02) + ECK.A0B(contextualFilter)) {
            return zA0Q;
        }
        return false;
    }
}
