package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.webkit.WebView;
import com.facebook.browser.lite.BrowserLiteInMainProcessIntentService;

/* loaded from: classes9.dex */
public abstract class N4N {
    public static void A00(Context context, Bundle bundle, String str, boolean z) {
        Intent intentA0E = C18N.A0E(context, BrowserLiteInMainProcessIntentService.class);
        intentA0E.putExtra("EXTRA_ACTION", str);
        if (bundle != null) {
            intentA0E.putExtras(bundle);
        }
        try {
            if (z) {
                intentA0E.putExtra("EXTRA_START_AS_SERVICE", true);
                C18O.A0M().A0E(context, intentA0E);
                return;
            }
            try {
                C0T3.A00(context, intentA0E, BrowserLiteInMainProcessIntentService.class, 560821342);
            } catch (RuntimeException e) {
                if (e.getCause() instanceof DeadObjectException) {
                    return;
                }
                if (!(e instanceof IllegalArgumentException) || !String.valueOf(e.getMessage()).contains("No such service")) {
                    throw e;
                }
                C18960nH.A0H("BrowserLiteInMainProcessIntentService", "Could not enqueue work", e);
            }
        } catch (SecurityException unused) {
        }
    }

    public static boolean A01(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        boolean z = false;
        try {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage == null || (packageManager = context.getPackageManager()) == null) {
                return false;
            }
            packageManager.getPackageInfo(currentWebViewPackage.packageName, 0);
            z = true;
            return true;
        } catch (Exception e) {
            C18960nH.A0I("BrowserLiteIntentServiceHelper", "Checking for WebView package failed", e);
            return z;
        }
    }
}
