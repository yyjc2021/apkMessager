package p000X;

import android.content.pm.ApplicationInfo;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FB5 extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        return ((((ApplicationInfo) C273418w.A0D(this.A01)).flags & 1) != 0) == ECJ.A1b(contextualFilter);
    }
}
