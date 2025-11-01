package p000X;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* renamed from: X.Mhr */
/* loaded from: classes9.dex */
public abstract class AbstractC47421Mhr {
    public static boolean A00(Context context, int i) throws PackageManager.NameNotFoundException {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) C32851as.A00(context).A00.getSystemService("appops");
            if (appOpsManager == null) {
                throw AnonymousClass001.A0R("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 64);
            C33301bf c33301bfA00 = C33301bf.A00(context);
            if (packageInfo != null) {
                if (!C33301bf.A01(packageInfo, false)) {
                    if (C33301bf.A01(packageInfo, true)) {
                        if (!GooglePlayServicesUtil.A03(c33301bfA00.A00)) {
                            Log.w(C18M.A00(748), "Test-keys aren't accepted on this build.");
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException | SecurityException unused) {
            return false;
        }
    }
}
