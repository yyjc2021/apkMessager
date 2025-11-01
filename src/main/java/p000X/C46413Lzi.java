package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Lzi */
/* loaded from: classes9.dex */
public final class C46413Lzi extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(132570);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean zA0Q = C24750yX.A0Q(0, quickPromotionDefinition, contextualFilter);
        boolean z = true;
        if (!Boolean.parseBoolean(contextualFilter._value)) {
            return zA0Q;
        }
        ImmutableList<QuickPromotionDefinition.Animation> immutableList = quickPromotionDefinition.animations;
        if (immutableList.isEmpty()) {
            return false;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            QuickPromotionDefinition.Animation animation = (QuickPromotionDefinition.Animation) c4ggA0e.next();
            String str = animation.f3814id;
            String str2 = animation.assetUrl;
            if (str != null && str2 != null) {
                C1I4 c1i4A00 = ((C100064lo) C273418w.A0D(this.A00)).A00(new C54652c6(new C54642c5(str, str2), str), C4G4.A01);
                c1i4A00.A01();
                boolean z2 = true;
                if (c1i4A00.A02.get() == null) {
                    z2 = false;
                    c1i4A00.A00();
                }
                z &= z2;
            }
        }
        return z;
    }
}
