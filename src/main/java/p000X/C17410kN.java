package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* renamed from: X.0kN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17410kN {
    public final Context A00;

    public String A00(String str, String str2) {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfo = this.A00.getPackageManager().getApplicationInfo(str2, 128);
            if (applicationInfo == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(C17410kN.class.getName(), "Error reading <meta-data> from AndroidManifest.xml.", e);
            return null;
        } catch (RuntimeException e2) {
            if (!AnonymousClass001.A1X(e2)) {
                throw e2;
            }
            Log.e(C17410kN.class.getName(), "Error reading <meta-data> from AndroidManifest.xml.", e2);
            return null;
        }
    }

    public C17410kN(Context context) {
        this.A00 = context;
    }
}
