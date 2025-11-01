package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCj */
/* loaded from: classes7.dex */
public final class C32355FCj extends AbstractC1519779e {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        Context context = this.A00;
        return AbstractC08530Ft.A00(context, AnonymousClass000.A00(0)) == 0 || AbstractC08530Ft.A00(context, AnonymousClass000.A00(25)) == 0;
    }
}
