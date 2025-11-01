package p000X;

import android.app.NotificationManager;
import android.content.Context;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCP extends AbstractC1519779e {
    public final Context A00 = C18N.A0D();

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        Context context = this.A00;
        C28051Cd c28051Cd = AbstractC84983xE.A00;
        C24750yX.A0G(context, 0);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        boolean z = !(notificationManager != null ? notificationManager.areNotificationsEnabled() : true);
        Boolean boolA09 = AbstractC18130li.A09(C24750yX.A04(contextualFilter._value));
        return z == (boolA09 != null ? boolA09.booleanValue() : true);
    }
}
