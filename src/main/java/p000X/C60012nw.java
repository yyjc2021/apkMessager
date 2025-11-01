package p000X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import java.util.HashSet;

/* renamed from: X.2nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60012nw {
    public final PackageManager A00;

    public C60012nw(PackageManager packageManager) {
        this.A00 = packageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C60142o9 A00() throws PackageManager.NameNotFoundException {
        EnumC60122o7 enumC60122o7;
        Bundle bundle;
        try {
            PackageManager packageManager = this.A00;
            PackageInfo packageInfo = packageManager.getPackageInfo("com.facebook.system", 4288);
            if (packageInfo.applicationInfo == null) {
                return null;
            }
            Integer numA00 = AbstractC60072o2.A00(packageInfo);
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null || signatureArr.length != 1) {
                enumC60122o7 = EnumC60122o7.FB_INSTALLER_UNKNOWN_SIGN;
            } else {
                Signature signature = signatureArr[0];
                if (AbstractC60082o3.A01.equals(signature)) {
                    enumC60122o7 = EnumC60122o7.FB_INSTALLER_OLD_SIGN;
                } else if (AbstractC60082o3.A00.equals(signature)) {
                    enumC60122o7 = EnumC60122o7.FB_INSTALLER_NEW_SIGN;
                } else if (AbstractC60082o3.A02.equals(signature)) {
                    enumC60122o7 = EnumC60122o7.FB_INSTALLER_UPDATE_ONLY_SIGN;
                } else {
                    try {
                        Signature[] signatureArr2 = packageManager.getPackageInfo("android", 64).signatures;
                        if (signatureArr2 != null && signatureArr2.length == 1 && signatureArr2[0].equals(signature)) {
                            enumC60122o7 = EnumC60122o7.FB_INSTALLER_OEM_SIGN;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        enumC60122o7 = EnumC60122o7.FB_INSTALLER_UNKNOWN_SIGN;
                    }
                }
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            int i = (applicationInfo == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null) ? 1 : bundle.getInt("com.facebook.system.api.level", 1);
            HashSet hashSet = new HashSet();
            HashSet hashSetA01 = AbstractC60072o2.A01(packageInfo);
            if (hashSetA01.contains("android.permission.INSTALL_PACKAGES")) {
                hashSet.add(EnumC60132o8.INSTALL);
            }
            if (hashSetA01.contains("android.permission.DELETE_PACKAGES")) {
                hashSet.add(EnumC60132o8.DELETE);
            }
            if (hashSetA01.contains("android.permission.CHANGE_COMPONENT_ENABLED_STATE")) {
                hashSet.add(EnumC60132o8.SET_COMPONENT_STATE);
            }
            if (hashSetA01.contains("android.permission.REAL_GET_TASKS")) {
                hashSet.add(EnumC60132o8.GET_RUNNING_APPS);
            }
            if (hashSetA01.contains("android.permission.INSTALL_PACKAGE_UPDATES")) {
                hashSet.add(EnumC60132o8.INSTALL_PACKAGE_UPDATES);
            }
            return new C60142o9(enumC60122o7, numA00, hashSet, packageInfo.versionCode, i, packageInfo.applicationInfo.enabled);
        } catch (PackageManager.NameNotFoundException unused2) {
            return null;
        }
    }
}
