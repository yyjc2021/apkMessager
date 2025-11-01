package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCi */
/* loaded from: classes7.dex */
public final class C32354FCi extends AbstractC1519779e {
    public final C273418w A00 = C273518x.A00(65777);

    /* JADX WARN: Removed duplicated region for block: B:28:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003e  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        Context contextA00 = FbInjector.A00();
        C0M4 c0m4 = this.A00.A00;
        boolean zA08 = ((L77) c0m4.get()).A08("android.permission.READ_EXTERNAL_STORAGE");
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            if (!((L77) c0m4.get()).A08(AbstractC22351AkC.A00(0))) {
                boolean z = ((L77) c0m4.get()).A08("android.permission.READ_MEDIA_IMAGES");
                if (z == ECJ.A1b(contextualFilter)) {
                    return true;
                }
            }
        } else if (i < 33 || contextA00.getApplicationInfo().targetSdkVersion < 33) {
            if (zA08 == ECJ.A1b(contextualFilter)) {
                return true;
            }
        } else if (!zA08) {
        }
        return false;
    }
}
