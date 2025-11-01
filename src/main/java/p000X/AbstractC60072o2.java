package p000X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.common.base.Preconditions;
import java.util.HashSet;

/* renamed from: X.2o2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC60072o2 {
    public static Integer A00(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo != null) {
            int i = applicationInfo.flags;
            return (((i & 1) != 0) || ((i & 128) != 0)) ? C0RG.A00 : C0RG.A01;
        }
        Preconditions.checkNotNull(applicationInfo);
        throw C0RU.createAndThrow();
    }

    public static HashSet A01(PackageInfo packageInfo) {
        int[] iArr;
        String[] strArr = packageInfo.requestedPermissions;
        if (strArr == null || (iArr = packageInfo.requestedPermissionsFlags) == null || strArr.length != iArr.length) {
            return AnonymousClass001.A0x();
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            String[] strArr2 = packageInfo.requestedPermissions;
            if (i >= strArr2.length) {
                return hashSet;
            }
            String str = strArr2[i];
            if ((packageInfo.requestedPermissionsFlags[i] & 2) != 0) {
                hashSet.add(str);
            }
            i++;
        }
    }
}
