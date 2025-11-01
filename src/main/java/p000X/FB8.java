package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FB8 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24750yX.A0G(contextualFilter, 1);
        try {
            long j = Long.parseLong(contextualFilter._value);
            InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
            return ((GBD) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 99104)).A01(j) != null;
        } catch (NumberFormatException unused) {
            C273418w.A06(this.A01).DBI("ClientHasTabFilter", AbstractC10760Rg.A0k("Param ", contextualFilter._value, " passed to client tab filter is not a valid number."));
            return false;
        }
    }
}
