package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Iterator;

/* renamed from: X.Lze */
/* loaded from: classes9.dex */
public final class C46409Lze extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C124825uC c124825uC = (C124825uC) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 98887);
        long j = Long.parseLong(contextualFilter._value);
        Iterator itA0v = C18O.A0v(contextualFilter.extraData);
        long jA01 = 0;
        while (itA0v.hasNext()) {
            jA01 += c124825uC.A01(EnumC124815uB.A04, AnonymousClass001.A0h(itA0v));
            if (jA01 >= j) {
                break;
            }
        }
        return jA01 < j;
    }
}
