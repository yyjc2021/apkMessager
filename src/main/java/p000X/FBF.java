package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class FBF extends AbstractC1519779e {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        C24750yX.A0G(contextualFilter, 1);
        boolean zA1b = ECJ.A1b(contextualFilter);
        String installerPackageName = ((PackageManager) C273418w.A0D(this.A02)).getInstallerPackageName(((Context) C273418w.A0D(this.A01)).getPackageName());
        ArrayList arrayList = AbstractC59982nt.A00;
        if (installerPackageName != null) {
            z = C18M.A00(1128).equals(installerPackageName);
        }
        return zA1b == z;
    }
}
