package p000X;

import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCy */
/* loaded from: classes7.dex */
public final class C32370FCy extends AbstractC1519779e {
    public final C273418w A01 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    public final C273418w A00 = AbstractC93734aB.A0d();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return ((C100884nR) C273418w.A0D(this.A01)).A04(C7V0.A00(C0RG.A00), null) + ECK.A0B(contextualFilter) >= C273418w.A00(this.A00);
    }
}
