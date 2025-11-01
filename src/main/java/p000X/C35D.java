package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;

/* renamed from: X.35D */
/* loaded from: classes2.dex */
public final class C35D extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        User userA0Y = C18P.A0Y();
        return userA0Y != null && userA0Y.A0W.asBoolean(false);
    }
}
