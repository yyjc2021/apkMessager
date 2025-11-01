package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCg */
/* loaded from: classes7.dex */
public final class C32352FCg extends AbstractC1519779e {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        return !new C55322dd(this.A00).A00.areNotificationsEnabled();
    }
}
