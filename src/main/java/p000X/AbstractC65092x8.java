package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65092x8 {
    @NeverInline
    public static String A00(Context context, C02P c02p, C45661za c45661za) {
        Resources resources;
        int i;
        int iOrdinal = c02p.ordinal();
        if (iOrdinal == 1) {
            resources = context.getResources();
            i = 2132022450;
        } else {
            if (iOrdinal != 0) {
                return A01(context, c45661za);
            }
            resources = context.getResources();
            i = 2132026101;
        }
        return resources.getString(i);
    }

    public static String A01(Context context, C45661za c45661za) {
        boolean zStartsWith = context.getPackageName().startsWith(AnonymousClass000.A00(27));
        ApplicationInfo applicationInfoA00 = AbstractC18840mw.A00(c45661za);
        if (zStartsWith) {
            if (applicationInfoA00 == null) {
                return "(unknown)";
            }
            int i = c45661za.A00.uid;
            int i2 = applicationInfoA00.uid;
            if (i != i2 && c45661za.A01.checkSignatures(i, i2) != 0) {
                return "(unknown)";
            }
        } else if (applicationInfoA00 == null) {
            return "(unknown)";
        }
        PackageManager packageManager = context.getPackageManager();
        AnonymousClass066.A00(packageManager);
        return packageManager.getApplicationLabel(applicationInfoA00).toString();
    }
}
