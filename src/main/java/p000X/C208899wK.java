package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import com.facebook.inject.FbInjector;
import java.util.List;

/* renamed from: X.9wK */
/* loaded from: classes5.dex */
public final class C208899wK {
    public final Context A01 = FbInjector.A00();
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00() throws PackageManager.NameNotFoundException, SecurityException {
        String str;
        Context context = this.A01;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            str = "Null activity manager when checking for foreground service of type MEDIA_PROJECTION.";
        } else {
            List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(50);
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                str = "Null package manager when checking for foreground service of type MEDIA_PROJECTION.";
            } else {
                try {
                    for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                        if (runningServiceInfo != null) {
                            ServiceInfo serviceInfo = packageManager.getServiceInfo(runningServiceInfo.service, 0);
                            C24750yX.A0C(serviceInfo);
                            serviceInfo.getForegroundServiceType();
                            runningServiceInfo.service.getClassName();
                        }
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    C273418w.A06(this.A00).DBK("ScreenSharingServiceChecker", "Failure when checking for foreground service of type MEDIA_PROJECTION.", e, 1);
                }
                str = "Foreground service of type MEDIA_PROJECTION not found.";
            }
        }
        C273418w.A06(this.A00).DBJ("ScreenSharingServiceChecker", str, 1);
    }
}
