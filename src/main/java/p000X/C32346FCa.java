package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCa */
/* loaded from: classes7.dex */
public final class C32346FCa extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(99045);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        EnumC83273tb enumC83273tb;
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value != null && (enumC83273tb = ((C33854Fwx) C273418w.A0D(this.A00)).A00) != null) {
            String str = contextualFilter._value;
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1K = AbstractC93764aE.A1K(str, i2);
                if (z) {
                    if (!zA1K) {
                        break;
                    }
                    length--;
                } else if (zA1K) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (AbstractC18140lj.A0c(AbstractC93754aD.A0o(length, i, str), enumC83273tb.stringValue, true)) {
                return true;
            }
        }
        return false;
    }
}
