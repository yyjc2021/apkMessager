package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FqD */
/* loaded from: classes7.dex */
public abstract class AbstractC33474FqD {
    public static final boolean A00(QuickPromotionDefinition.Action action) {
        String str;
        return action == null || action.dismissPromotion || (str = action.url) == null || str.length() == 0;
    }
}
