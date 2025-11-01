package p000X;

import android.content.pm.PackageItemInfo;
import java.util.Comparator;

/* renamed from: X.0y4 */
/* loaded from: classes.dex */
public final class C24540y4 implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        PackageItemInfo packageItemInfo = (PackageItemInfo) obj;
        PackageItemInfo packageItemInfo2 = (PackageItemInfo) obj2;
        C24750yX.A0I(packageItemInfo, packageItemInfo2);
        String str = packageItemInfo.name;
        String str2 = packageItemInfo2.name;
        C24750yX.A0B(str2);
        return str.compareTo(str2);
    }
}
