package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;

/* renamed from: X.0Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC10770Rh extends AnonymousClass177 {
    public static void A00(Context context, PackageManager packageManager, ArrayList arrayList) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 642);
        C24750yX.A0C(packageInfo);
        arrayList.addAll(C0y6.A00(context, packageInfo.receivers));
        PackageInfo packageInfo2 = packageManager.getPackageInfo(context.getPackageName(), 641);
        C24750yX.A0C(packageInfo2);
        arrayList.addAll(C0y6.A00(context, packageInfo2.activities));
        PackageInfo packageInfo3 = packageManager.getPackageInfo(context.getPackageName(), 648);
        C24750yX.A0C(packageInfo3);
        arrayList.addAll(C0y6.A00(context, packageInfo3.providers));
        PackageInfo packageInfo4 = packageManager.getPackageInfo(context.getPackageName(), 644);
        C24750yX.A0C(packageInfo4);
        arrayList.addAll(C0y6.A00(context, packageInfo4.services));
        C0VB.A02(arrayList, new C24540y4());
    }
}
