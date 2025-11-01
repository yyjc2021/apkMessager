package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* renamed from: X.Jrq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41925Jrq {
    public static Intent A00(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent == null) {
            try {
                String strA02 = A02(activity.getComponentName(), activity);
                parentActivityIntent = null;
                if (strA02 != null) {
                    ComponentName componentName = new ComponentName(activity, strA02);
                    try {
                        return A02(componentName, activity) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.e("NavUtils", AbstractC10760Rg.A0k("getParentActivityIntent: bad parentActivityName '", strA02, "' in manifest"));
                        return null;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalArgumentException(e);
            }
        }
        return parentActivityIntent;
    }

    public static Intent A01(ComponentName componentName, Context context) {
        String strA02 = A02(componentName, context);
        if (strA02 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strA02);
        return A02(componentName2, context) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String A02(ComponentName componentName, Context context) throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 640 | (Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432));
        String string = activityInfo.parentActivityName;
        if (string == null) {
            Bundle bundle = ((PackageItemInfo) activityInfo).metaData;
            if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
                return null;
            }
            if (string.charAt(0) == '.') {
                return AbstractC10760Rg.A0Z(context.getPackageName(), string);
            }
        }
        return string;
    }

    public static void A03(Activity activity) {
        Intent intentA00 = A00(activity);
        if (intentA00 == null) {
            throw C18O.A0S("Activity ", AnonymousClass001.A0X(activity), " does not have a parent activity name specified. (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data>  element in your manifest?)");
        }
        activity.navigateUpTo(intentA00);
    }
}
