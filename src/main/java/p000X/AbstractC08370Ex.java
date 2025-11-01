package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.0Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08370Ex {
    public static final ApplicationInfo A00(Context context, String str, int i) {
        C24750yX.A0G(str, 1);
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(i)) : packageManager.getApplicationInfo(str, i);
        if (applicationInfo != null) {
            return applicationInfo;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final ProviderInfo A01(Context context, String str, int i) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(str, 1);
        PackageManager packageManager = context.getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? packageManager.resolveContentProvider(str, PackageManager.ComponentInfoFlags.of(i)) : packageManager.resolveContentProvider(str, i);
    }

    public static final List A03(Context context, Intent intent, int i) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(i)) : packageManager.queryIntentActivities(intent, i);
        if (listQueryIntentActivities != null) {
            return listQueryIntentActivities;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static final String[] A04(Context context, int i) {
        C24750yX.A0G(context, 0);
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || packagesForUid.length == 0) {
            throw new PackageManager.NameNotFoundException(AbstractC10760Rg.A0V("Unable to get package names for uid ", i));
        }
        return packagesForUid;
    }

    public static final C07740Cb A02(Context context, String str, int i) {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(i)) : packageManager.getPackageInfo(str, i);
        if (packageInfo != null) {
            return new C07740Cb(packageInfo);
        }
        throw new PackageManager.NameNotFoundException(AbstractC10760Rg.A0Z("PackageManager returned null PackageInfo for ", str));
    }
}
