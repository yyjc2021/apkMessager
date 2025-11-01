package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Lzj */
/* loaded from: classes9.dex */
public final class C46414Lzj extends AbstractC1519779e {
    public final C50e A00 = (C50e) C272118f.A01(49240);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str;
        C24750yX.A0G(contextualFilter, 1);
        C57261Sjt c57261SjtA08 = this.A00.A08(C1BN.A02(), contextualFilter._value);
        if (c57261SjtA08 == null || (str = c57261SjtA08.A03) == null) {
            str = "";
        }
        return str.length() > 0;
    }
}
