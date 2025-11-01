package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.35A */
/* loaded from: classes2.dex */
public final class C35A extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C58322jN c58322jN = (C58322jN) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A08(null, interfaceC76673fl, 65552)), 67979);
        return c58322jN.A01() && c58322jN.A00() >= Integer.parseInt(contextualFilter._value);
    }
}
