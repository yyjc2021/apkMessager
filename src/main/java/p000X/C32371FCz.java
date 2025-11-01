package p000X;

import com.facebook.quickpromotion.event.QuickPromotionEventManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCz */
/* loaded from: classes7.dex */
public final class C32371FCz extends AbstractC1519779e {
    public final C273418w A01 = C273518x.A00(98705);
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return ((QuickPromotionEventManager) C273418w.A0D(this.A01)).A00 + ECK.A0B(contextualFilter) >= C273418w.A00(this.A00);
    }
}
