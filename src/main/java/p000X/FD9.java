package p000X;

import android.app.NotificationChannel;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FD9 extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(66069);

    public static final boolean A00(C40341pU c40341pU, QuickPromotionDefinition.ContextualFilter contextualFilter) {
        C24750yX.A0G(c40341pU, 1);
        NotificationChannel notificationChannelA0E = c40341pU.A0E(AbstractC76793hO.A00(184));
        if (notificationChannelA0E != null) {
            if (notificationChannelA0E.canBypassDnd() == ECJ.A1b(contextualFilter)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value.length() != 0) {
            return A00((C40341pU) C273418w.A0D(this.A00), contextualFilter);
        }
        return false;
    }
}
