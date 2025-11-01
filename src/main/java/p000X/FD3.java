package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FD3 extends AbstractC1519779e {
    public final C273418w A01 = C273318u.A00(98311);
    public final C273418w A00 = C18N.A0L();
    public final Context A02 = FbInjector.A00();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        C78233kH c78233kH = (C78233kH) C273418w.A0D(this.A01);
        Context context = this.A02;
        C24750yX.A0B(context);
        return c78233kH.A00(context) == ECJ.A1b(contextualFilter) && !C273418w.A0B(this.A00).BRj(C1UP.A02);
    }
}
