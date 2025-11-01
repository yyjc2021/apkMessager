package com.facebook.appcomponentmanager;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import p000X.AnonymousClass001;
import p000X.AnonymousClass030;
import p000X.C0T3;
import p000X.C12670ab;
import p000X.C12700ae;
import p000X.C18960nH;
import p000X.C19520oC;
import p000X.C21590ru;

/* loaded from: classes.dex */
public class AppComponentManagerService extends C0T3 {
    @Override // p000X.C0T3
    public void A05(Intent intent) throws Throwable {
        C21590ru c21590ruA00;
        intent.getAction();
        if (AnonymousClass001.A1W("com.facebook.appcomponentmanager.ACTION_ENABLE_COMPONENTS", intent)) {
            try {
                AnonymousClass030.A05(this);
                Intent intentA08 = AnonymousClass001.A08("com.facebook.appcomponentmanager.ENABLING_CMPS_DONE");
                intentA08.setPackage(getPackageName());
                sendBroadcast(intentA08);
                return;
            } catch (RuntimeException e) {
                th = e;
                C18960nH.A0H("AppComponentManagerService", "Exception while enabling components. Aborting.", th);
                c21590ruA00 = C19520oC.A00();
                if (c21590ruA00 == null) {
                    return;
                }
            }
        } else {
            if (!AnonymousClass001.A1W("com.facebook.appcomponentmanager.ACTION_EFNORCE_MANIFEST_CONSISTENCY", intent)) {
                return;
            }
            PackageManager packageManager = getPackageManager();
            C12700ae c12700ae = new C12700ae();
            File fileA0G = AnonymousClass001.A0G(getApplicationInfo().sourceDir);
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(getPackageName(), 0);
                C12670ab c12670abA03 = c12700ae.A03(fileA0G);
                int i = packageInfo.versionCode;
                String string = Integer.toString(i);
                String str = c12670abA03.A01;
                if (string.equals(str) && packageInfo.versionName.equals(c12670abA03.A02) && packageInfo.packageName.equals(c12670abA03.A00)) {
                    return;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("PackageInfo{package=");
                AnonymousClass001.A1F(packageInfo.packageName, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "versionCode=", sbA0k);
                sbA0k.append(i);
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                sbA0k.append("versionName=");
                sbA0k.append(packageInfo.versionName);
                sbA0k.append("} ,");
                sbA0k.append("Manifest{package=");
                AnonymousClass001.A1F(c12670abA03.A00, ", ", "versionCode=", sbA0k);
                AnonymousClass001.A1F(str, ", ", "versionName=", sbA0k);
                sbA0k.append(c12670abA03.A02);
                sbA0k.append(", ");
                sbA0k.append("activities=");
                sbA0k.append(c12670abA03.A03.size());
                sbA0k.append(", ");
                sbA0k.append("receivers=");
                sbA0k.append(c12670abA03.A05.size());
                sbA0k.append(", ");
                sbA0k.append("services=");
                sbA0k.append(c12670abA03.A06.size());
                sbA0k.append(", ");
                sbA0k.append("providers=");
                sbA0k.append(c12670abA03.A04.size());
                throw AnonymousClass001.A0Q("}", sbA0k);
            } catch (Throwable th) {
                th = th;
                c21590ruA00 = C19520oC.A00();
                if (c21590ruA00 == null) {
                    C18960nH.A0H("AppComponentManagerService", "enforceManifestConsistency failed", th);
                    return;
                }
            }
        }
        c21590ruA00.A00(th);
    }
}
