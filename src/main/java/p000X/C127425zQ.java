package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5zQ */
/* loaded from: classes4.dex */
public final class C127425zQ {
    public static final ComponentName A01 = new ComponentName("", "");
    public static final ImmutableList A02 = ImmutableList.m413of((Object) "com.htc.launcher", (Object) "com.sec.android.app.twlauncher", (Object) "com.sec.android.app.launcher");
    public static final ImmutableList A03 = ImmutableList.m412of((Object) "com.google.android.googlequicksearchbox", (Object) "com.android.launcher");
    public Context A00;

    public static ComponentName A00(C127425zQ c127425zQ) {
        PackageManager packageManager = c127425zQ.A00.getPackageManager();
        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(12));
        intentA08.addCategory("android.intent.category.HOME");
        try {
            Preconditions.checkNotNull(packageManager);
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intentA08, 0);
            Preconditions.checkNotNull(resolveInfoResolveActivity);
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            Preconditions.checkNotNull(activityInfo);
            return new ComponentName(((PackageItemInfo) activityInfo).packageName, ((PackageItemInfo) activityInfo).name);
        } catch (Exception unused) {
            return A01;
        }
    }

    public boolean A01() {
        if (Build.VERSION.SDK_INT < 30) {
            return A00(this).getPackageName().equals("com.bbk.launcher2");
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("vivo") || str.equalsIgnoreCase("iQOO");
    }
}
