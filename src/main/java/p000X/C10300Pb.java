package p000X;

import android.content.pm.PackageItemInfo;
import java.util.Comparator;
import java.util.Set;

/* renamed from: X.0Pb */
/* loaded from: classes.dex */
public final class C10300Pb implements Comparator {
    public static final Set A00 = AnonymousClass001.A0y(new String[]{"com.facebook.lite", "com.facebook.liteqa", "com.instagram.lite"});

    public static int A00(String str) {
        C24750yX.A0G(str, 0);
        if (C24750yX.A0W("com.facebook", 1, str) || C24750yX.A0W("com.instagram", 1, str) || C24750yX.A0W("com.oculus", 1, str) || C24750yX.A0W("com.meta", 1, str) || C24750yX.A0W("com.whatsapp", 1, str) || C24750yX.A0W("com.leaplock", 1, str) || C24750yX.A0W("com.mapillary", 1, str)) {
            return A00.contains(str) ? 1 : 0;
        }
        return 2;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        PackageItemInfo packageItemInfo = (PackageItemInfo) obj;
        PackageItemInfo packageItemInfo2 = (PackageItemInfo) obj2;
        int iCompareTo = Integer.valueOf(A00(packageItemInfo.packageName)).compareTo(Integer.valueOf(A00(packageItemInfo2.packageName)));
        return iCompareTo == 0 ? packageItemInfo.packageName.compareTo(packageItemInfo2.packageName) : iCompareTo;
    }
}
