package p000X;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GI2 {
    public final PackageManager A01 = (PackageManager) C272118f.A01(131194);
    public final ApplicationInfo A00 = (ApplicationInfo) AbstractC93744aC.A0b(131199);

    /* JADX WARN: Removed duplicated region for block: B:38:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C08060Dl A00(Intent intent, ApplicationInfo applicationInfo, PackageManager packageManager) {
        boolean z;
        List<ResolveInfo> listA0t = AnonymousClass001.A0t();
        try {
            listA0t = packageManager.queryIntentActivities(intent, 64);
        } catch (RuntimeException e) {
            C18960nH.A0I("SecureContextHelperUtil", "Cannot query PackageManager.", e);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<ResolveInfo> it = listA0t.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            int i = applicationInfo.uid;
            int i2 = ((ComponentInfo) activityInfo).applicationInfo.uid;
            if (i != i2) {
                z = packageManager.checkSignatures(i, i2) == 0;
            }
            if (z) {
                arrayListA0t.add(activityInfo);
            }
        }
        return new C08060Dl(arrayListA0t);
    }
}
