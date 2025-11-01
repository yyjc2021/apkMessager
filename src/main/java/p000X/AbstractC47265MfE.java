package p000X;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.oxygen.preloads.sdk.firstparty.settings.TosAcceptedFlag;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.MfE */
/* loaded from: classes9.dex */
public abstract class AbstractC47265MfE {
    public static void A00(Context context, boolean z) {
        C46690MLu c46690MLu;
        int iUpdate;
        try {
            PackageManager packageManager = context.getPackageManager();
            Preconditions.checkNotNull(packageManager);
            packageManager.getPackageInfo("com.facebook.appmanager", 0);
            PackageManager packageManager2 = context.getPackageManager();
            String packageName = context.getPackageName();
            ContentResolver contentResolver = context.getContentResolver();
            ComponentName componentName = new ComponentName(context, (Class<?>) TosAcceptedFlag.class);
            Preconditions.checkNotNull(packageManager2);
            if (packageManager2.getComponentEnabledSetting(componentName) != 1) {
                packageManager2.setComponentEnabledSetting(componentName, 1, 1);
                C60002nv c60002nv = new C60002nv(context, context.getPackageManager());
                if (z && c60002nv.A01(2)) {
                    ContentValues contentValues = new ContentValues();
                    C18N.A1B(contentValues, "terms_of_service_accepted", 1);
                    try {
                        iUpdate = contentResolver.update(AbstractC44813L6s.A05(packageName), contentValues, null, null);
                    } catch (IllegalArgumentException e) {
                        c46690MLu = new C46690MLu("Could not resolve content uri for firstparty settings", e);
                        c46690MLu.reason = 1;
                    } catch (Throwable th) {
                        c46690MLu = new C46690MLu("Unexpected failure.", th);
                        c46690MLu.reason = 0;
                    }
                    if (iUpdate != 1) {
                        c46690MLu = new C46690MLu(AbstractC10760Rg.A0V("Expected 1 row changed, actually ", iUpdate));
                        c46690MLu.reason = 2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        throw c46690MLu;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
