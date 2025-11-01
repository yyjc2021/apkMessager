package p000X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: X.0mw */
/* loaded from: classes.dex */
public abstract class AbstractC18840mw {
    public final ApplicationInfo A00;
    public final PackageManager A01;

    public PackageInfo A02(String str, int i) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = null;
        try {
            packageInfo = this.A01.getPackageInfo(str, i);
            return packageInfo;
        } catch (PackageManager.NameNotFoundException unused) {
            return packageInfo;
        } catch (RuntimeException e) {
            if (AnonymousClass001.A1X(e)) {
                return packageInfo;
            }
            throw e;
        }
    }

    public static ApplicationInfo A00(AbstractC18840mw abstractC18840mw) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo = null;
        try {
            applicationInfo = abstractC18840mw.A01.getApplicationInfo("com.facebook.orca", 0);
            return applicationInfo;
        } catch (PackageManager.NameNotFoundException unused) {
            return applicationInfo;
        } catch (RuntimeException e) {
            if (AnonymousClass001.A1X(e)) {
                return applicationInfo;
            }
            throw e;
        }
    }

    public AbstractC18840mw(ApplicationInfo applicationInfo, PackageManager packageManager) {
        this.A01 = packageManager;
        this.A00 = applicationInfo;
    }

    public PackageInfo A01(String str, int i) {
        PackageInfo packageInfoA02 = A02(str, i);
        if (packageInfoA02 == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfoA02.applicationInfo;
        int i2 = this.A00.uid;
        int i3 = applicationInfo.uid;
        if (i2 == i3 || this.A01.checkSignatures(i2, i3) == 0) {
            return packageInfoA02;
        }
        return null;
    }
}
