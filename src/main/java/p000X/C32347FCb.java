package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCb */
/* loaded from: classes7.dex */
public final class C32347FCb extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(99045);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        EnumC83273tb enumC83273tb = ((C33854Fwx) C273418w.A0D(this.A00)).A00;
        return enumC83273tb != null && enumC83273tb.ordinal() == Integer.parseInt(contextualFilter._value);
    }
}
