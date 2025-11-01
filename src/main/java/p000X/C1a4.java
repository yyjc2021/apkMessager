package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1a4, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1a4 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List A00(Class cls, Object obj) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        String strA0e;
        Context context = (Context) obj;
        Bundle bundle = null;
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (packageManager == null) {
            strA0e = "Context has no PackageManager.";
        } else {
            ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
            if (serviceInfo != null) {
                bundle = ((PackageItemInfo) serviceInfo).metaData;
                if (bundle != null) {
                    Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                    return Collections.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (String str : bundle.keySet()) {
                    if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                        arrayList.add(str.substring(31));
                    }
                }
                return arrayList;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(cls);
            strA0e = AnonymousClass001.A0e(" has no service info.", sbA0k);
        }
        Log.w("ComponentDiscovery", strA0e);
        if (bundle != null) {
        }
    }
}
