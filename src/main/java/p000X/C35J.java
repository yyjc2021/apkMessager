package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.35J */
/* loaded from: classes2.dex */
public final class C35J extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        C21y c21y = (C21y) AbstractC29061Hl.A06(C18P.A0K(), 82163);
        C21y.A04(c21y);
        MutableLiveData mutableLiveData = c21y.A02;
        return mutableLiveData.getValue() != EnumC463221z.A04 && C18O.A1W(mutableLiveData.getValue(), EnumC463221z.A02) == Boolean.parseBoolean(contextualFilter._value);
    }
}
