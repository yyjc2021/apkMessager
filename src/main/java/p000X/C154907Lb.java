package p000X;

import android.app.Activity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.7Lb */
/* loaded from: classes4.dex */
public final class C154907Lb extends AbstractC1519779e {
    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        Activity activityA0D = ((C1GO) C272118f.A01(65725)).A0D();
        if (activityA0D == null) {
            return false;
        }
        L77 l77 = (L77) C272118f.A01(65777);
        return (l77.A05(activityA0D, "android.permission.ACCESS_COARSE_LOCATION") || l77.A08("android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
    }
}
