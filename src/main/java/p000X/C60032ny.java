package p000X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;

/* renamed from: X.2ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60032ny {
    public final PackageManager A00;

    public C60032ny(PackageManager packageManager) {
        this.A00 = packageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C60112o6 A00() throws PackageManager.NameNotFoundException {
        Integer num;
        Integer num2;
        Bundle bundle;
        String str;
        try {
            PackageInfo packageInfo = this.A00.getPackageInfo("com.facebook.appmanager", 192);
            if (packageInfo.applicationInfo == null) {
                return null;
            }
            Integer numA00 = AbstractC60072o2.A00(packageInfo);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo == null || (str = applicationInfo.dataDir) == null) {
                num = C0RG.A0C;
            } else if (str.contains("/0/")) {
                num = C0RG.A00;
            } else if (applicationInfo.dataDir.contains("/10/")) {
                num = C0RG.A01;
            }
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null || signatureArr.length != 1) {
                num2 = C0RG.A0N;
            } else {
                Signature signature = signatureArr[0];
                if (AbstractC60082o3.A01.equals(signature)) {
                    num2 = C0RG.A00;
                } else if (AbstractC60082o3.A00.equals(signature)) {
                    num2 = C0RG.A01;
                } else if (AbstractC60082o3.A02.equals(signature)) {
                    num2 = C0RG.A0C;
                }
            }
            int i = packageInfo.versionCode >= 20297189 ? 1 : -1;
            ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
            if (applicationInfo2 != null && (bundle = ((PackageItemInfo) applicationInfo2).metaData) != null) {
                i = bundle.getInt("com.facebook.appmanager.api.level", i);
            }
            ApplicationInfo applicationInfo3 = packageInfo.applicationInfo;
            return new C60112o6(numA00, num, num2, packageInfo.versionName, packageInfo.versionCode, i, applicationInfo3.targetSdkVersion, applicationInfo3.enabled);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
