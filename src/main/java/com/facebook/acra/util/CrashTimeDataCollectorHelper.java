package com.facebook.acra.util;

import android.os.Build;
import android.os.Process;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19000nL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass066;
import p000X.C18960nH;

/* loaded from: classes.dex */
public class CrashTimeDataCollectorHelper {
    public static final String LOG_TAG = "ACRA";
    public static final String TIME_STAMP_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.000ZZZZZ";

    public static String formatTimestamp(long j) {
        return new SimpleDateFormat(TIME_STAMP_FORMAT, Locale.US).format(new Date(j));
    }

    public static String getJailStatus() {
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return "yes";
        }
        try {
            if (AnonymousClass001.A1V("/system/app/Superuser.apk")) {
                return "yes";
            }
        } catch (Exception e) {
            C18960nH.A0Q(LOG_TAG, e, "Failed to find Superuser.pak");
        }
        Map<String, String> map = System.getenv();
        if (map == null) {
            return "no";
        }
        String str2 = map.get("PATH");
        AnonymousClass066.A00(str2);
        for (String str3 : str2.split(":")) {
            try {
            } catch (Exception e2) {
                C18960nH.A0Q(LOG_TAG, e2, "Failed to find su binary in the PATH");
            }
            if (AnonymousClass001.A1V(AbstractC10760Rg.A0Z(str3, "/su"))) {
                return "yes";
            }
        }
        return "no";
    }

    public static String formatAppInstallTime(long j) {
        return formatTimestamp(j);
    }

    public static String formatAppUpgradeTime(long j) {
        return formatTimestamp(j);
    }

    public static UUID generateReportUuid() {
        try {
            return UUID.randomUUID();
        } catch (Throwable th) {
            AbstractC19000nL.A04(LOG_TAG, "Failed to generate random UUID", th);
            return UUID.nameUUIDFromBytes(String.format("%s-%s-%s", AnonymousClass002.A06(), Long.valueOf(System.nanoTime()), Integer.valueOf(Process.myTid())).getBytes());
        }
    }
}
