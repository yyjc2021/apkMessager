package p000X;

import android.content.pm.PackageManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FCZ extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(131194);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws PackageManager.NameNotFoundException {
        boolean z;
        C24750yX.A0G(contextualFilter, 1);
        if (contextualFilter._value == null) {
            throw AnonymousClass001.A0O();
        }
        try {
            ((PackageManager) C273418w.A0D(this.A00)).getApplicationInfo("com.facebook.orca", 0);
            z = true;
        } catch (PackageManager.NameNotFoundException unused) {
            z = false;
        }
        return z == ECJ.A1b(contextualFilter);
    }
}
