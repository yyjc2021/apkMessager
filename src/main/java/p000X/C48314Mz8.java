package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.oxygen.preloads.integration.tosacceptance.TosAcceptedFlagComponent;
import com.google.common.base.Preconditions;

/* renamed from: X.Mz8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48314Mz8 {
    public final C0M4 A01 = AbstractC93744aC.A0G();
    public final C0M4 A00 = AbstractC93744aC.A0F();

    public void A00(Context context, boolean z) throws PackageManager.NameNotFoundException {
        try {
            try {
                PackageManager packageManager = context.getPackageManager();
                Preconditions.checkNotNull(packageManager);
                packageManager.getPackageInfo("com.facebook.appmanager", 0);
                PackageManager packageManager2 = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, (Class<?>) TosAcceptedFlagComponent.class);
                Preconditions.checkNotNull(packageManager2);
                if (packageManager2.getComponentEnabledSetting(componentName) != 1) {
                    packageManager2.setComponentEnabledSetting(componentName, 1, 1);
                }
                AbstractC47265MfE.A00(context, z);
            } catch (C46690MLu e) {
                C18N.A0I(this.A01).DBS(C47263MfC.class.getName(), "Unable to push ToS accepted setting to appmanager", e);
                return;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        C48c c48cA0V = C18P.A0V(this.A00);
        c48cA0V.Ck8(AbstractC40583JJz.A02, 2);
        c48cA0V.commit();
    }
}
