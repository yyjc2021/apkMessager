package p000X;

import android.content.Context;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9TZ */
/* loaded from: classes5.dex */
public final class C9TZ extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        return AbstractC165637oT.A0C((Context) C273418w.A0D(this.A01)).isBackgroundRestricted();
    }
}
