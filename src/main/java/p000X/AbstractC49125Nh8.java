package p000X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Nh8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49125Nh8 implements OZW {
    public static boolean A02(Context context, Uri uri, Bundle bundle) {
        boolean z = bundle.getBoolean("can_use_alley_oop", false);
        ArrayList<String> stringArrayList = bundle.getStringArrayList("package_names");
        if (stringArrayList == null) {
            return false;
        }
        if ((context instanceof Activity) && AbstractC44811L6q.A1U(uri, "play.google.com") && uri.getQueryParameter("listing") == null && z) {
            Intent intentA09 = AbstractC44812L6r.A09(uri.toString().replace("https://play.google.com/store/apps/", "market://"));
            intentA09.putExtra("callerId", "com.facebook.katana");
            intentA09.putExtra("overlay", true);
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intentA09, 65536).iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    if (activityInfo != null && stringArrayList.contains(((PackageItemInfo) activityInfo).packageName)) {
                        Activity activity = (Activity) context;
                        List list = AbstractC48714NMp.A00;
                        if (activity != null) {
                            try {
                                AbstractC48714NMp.A01(intentA09, MNM.A00);
                                C09a.A00().A09().A0A(activity, intentA09, 0);
                                return true;
                            } catch (ActivityNotFoundException e) {
                                C18960nH.A0J("BrowserContextHelper", "Failed to launch activity", e);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.addFlags(268435456);
        intentA0C.setData(uri);
        PackageManager packageManager2 = context.getPackageManager();
        if (packageManager2 != null) {
            Iterator<ResolveInfo> it2 = packageManager2.queryIntentActivities(intentA0C, 65536).iterator();
            while (it2.hasNext()) {
                ActivityInfo activityInfo2 = it2.next().activityInfo;
                if (activityInfo2 != null) {
                    String str = ((PackageItemInfo) activityInfo2).packageName;
                    if (stringArrayList.contains(str)) {
                        Intent intent = new Intent(intentA0C);
                        AbstractC44811L6q.A0u(intent, str, ((PackageItemInfo) activityInfo2).name);
                        if (AbstractC48714NMp.A02(context, intent)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }
}
