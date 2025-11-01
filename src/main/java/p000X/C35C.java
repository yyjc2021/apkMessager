package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.35C */
/* loaded from: classes2.dex */
public final class C35C extends AbstractC1519779e {
    public C1Ae A00;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C21y c21y = (C21y) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A08(null, interfaceC76673fl, 65552)), 82163);
        C21y.A04(c21y);
        MutableLiveData mutableLiveData = c21y.A03;
        return mutableLiveData.getValue() != AnonymousClass220.A04 && C18O.A1W(mutableLiveData.getValue(), AnonymousClass220.A03) == Boolean.parseBoolean(contextualFilter._value);
    }
}
