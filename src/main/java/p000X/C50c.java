package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.telephony.TelephonyManager;
import com.google.common.base.Preconditions;

/* renamed from: X.50c */
/* loaded from: classes4.dex */
public abstract class C50c {
    /* JADX WARN: Removed duplicated region for block: B:162:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C50d A00(Context context) throws PackageManager.NameNotFoundException {
        TelephonyManager telephonyManager;
        Integer num;
        PackageManager packageManager = context.getPackageManager();
        String strA00 = AnonymousClass000.A00(217);
        ComponentName componentName = new ComponentName(strA00, "com.facebook.oxygen.appmanager.firstparty.tos.ShouldAcceptTos");
        ComponentName componentName2 = new ComponentName(strA00, "com.facebook.oxygen.appmanager.firstparty.tos.ShouldShowExplicitTos");
        try {
            Preconditions.checkNotNull(packageManager);
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
            int componentEnabledSetting2 = packageManager.getComponentEnabledSetting(componentName2);
            if (componentEnabledSetting != 0 && componentEnabledSetting2 != 0) {
                return new C50d(C0RG.A01, AnonymousClass001.A1P(componentEnabledSetting, 1), componentEnabledSetting2 == 1);
            }
            PackageManager packageManager2 = context.getPackageManager();
            try {
                Preconditions.checkNotNull(packageManager2);
                packageManager2.getReceiverInfo(componentName, 0);
                PackageManager packageManager3 = context.getPackageManager();
                Preconditions.checkNotNull(packageManager3);
                packageManager3.getReceiverInfo(componentName2, 0);
                PackageManager packageManager4 = context.getPackageManager();
                try {
                    Preconditions.checkNotNull(packageManager4);
                    PackageInfo packageInfo = packageManager4.getPackageInfo(strA00, 0);
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    Preconditions.checkNotNull(applicationInfo);
                    if ((applicationInfo.flags & 1) != 0 || (packageInfo.applicationInfo.flags & 128) != 0) {
                        return new C50d(C0RG.A0C, true, true);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                return new C50d(C0RG.A0C, true, false);
            } catch (PackageManager.NameNotFoundException unused2) {
                PackageManager packageManager5 = context.getPackageManager();
                ComponentName componentName3 = new ComponentName(strA00, "com.facebook.oxygen.appmanager.firstparty.tos.ShouldShowTos");
                C50d c50d = null;
                try {
                    try {
                        Preconditions.checkNotNull(packageManager5);
                        int componentEnabledSetting3 = packageManager5.getComponentEnabledSetting(componentName3);
                        if (componentEnabledSetting3 != 0) {
                            boolean z = componentEnabledSetting3 == 1;
                            return new C50d(C0RG.A01, z, z);
                        }
                        PackageManager packageManager6 = context.getPackageManager();
                        Preconditions.checkNotNull(packageManager6);
                        packageManager6.getReceiverInfo(componentName3, 0);
                        return new C50d(C0RG.A0C, true, true);
                    } catch (Throwable unused3) {
                        if (c50d != null) {
                        }
                        Object systemService = context.getSystemService("phone");
                        Preconditions.checkNotNull(systemService);
                        telephonyManager = (TelephonyManager) systemService;
                        if (telephonyManager.getSimState() == 5) {
                        }
                        return new C50d(num, true, true);
                    }
                } catch (IllegalArgumentException unused4) {
                    c50d = new C50d(C0RG.A0Y, false, false);
                    if (c50d != null) {
                        return c50d;
                    }
                    Object systemService2 = context.getSystemService("phone");
                    Preconditions.checkNotNull(systemService2);
                    telephonyManager = (TelephonyManager) systemService2;
                    if (telephonyManager.getSimState() == 5) {
                        Preconditions.checkNotNull(systemService2);
                        String simOperator = telephonyManager.getSimOperator();
                        if (!simOperator.startsWith("2") && !simOperator.startsWith("302")) {
                            return new C50d(C0RG.A15, true, false);
                        }
                        num = C0RG.A0u;
                    } else {
                        num = C0RG.A0j;
                    }
                    return new C50d(num, true, true);
                }
            }
        } catch (IllegalArgumentException unused5) {
            return new C50d(C0RG.A0Y, false, false);
        } catch (Throwable unused6) {
            Object systemService22 = context.getSystemService("phone");
            Preconditions.checkNotNull(systemService22);
            telephonyManager = (TelephonyManager) systemService22;
            if (telephonyManager.getSimState() == 5) {
            }
            return new C50d(num, true, true);
        }
    }
}
