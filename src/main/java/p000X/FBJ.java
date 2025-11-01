package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes7.dex */
public final class FBJ extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) throws NumberFormatException {
        C24750yX.A0G(contextualFilter, 1);
        int i = Integer.parseInt(contextualFilter._value);
        AbstractC18840mw abstractC18840mw = (AbstractC18840mw) C273418w.A0D(this.A01);
        String packageName = ((Context) C273418w.A0D(this.A03)).getPackageName();
        PackageInfo packageInfoA01 = packageName.startsWith(AnonymousClass000.A00(27)) ? abstractC18840mw.A01(packageName, 0) : abstractC18840mw.A02(packageName, 0);
        if (packageInfoA01 != null) {
            if (C273418w.A00(this.A02) - Math.max(packageInfoA01.firstInstallTime, packageInfoA01.lastUpdateTime) > i * 3600000) {
                return true;
            }
        }
        return false;
    }
}
