package com.facebook.messaging.quickpromotion.filter;

import com.mapbox.mapboxsdk.BuildConfig;
import com.meta.common.appcontext.AppContext;
import java.util.Map;
import p000X.C20050pB;
import p000X.C2XR;
import p000X.C2XT;
import p000X.C4ED;
import p000X.C51V;
import p000X.C55322dd;

/* loaded from: classes2.dex */
public final class QPFilterDispatcher {
    public static final QPFilterDispatcher INSTANCE = new QPFilterDispatcher();
    public static Map externalFilters;
    public static boolean initialized;
    public static C2XT qpFilterHandler;

    static {
        synchronized (C2XR.class) {
            if (!C2XR.A00) {
                C20050pB.loadLibrary("messengerqpfilterdispatcherjni");
                C2XR.A00 = true;
            }
        }
    }

    public static final int evaluateQPFilter(String str, String str2, Long l, Double d, Boolean bool, Map map) {
        boolean zAreNotificationsEnabled;
        C4ED c4ed;
        Map map2 = externalFilters;
        boolean zBooleanValue = true;
        if (map2 == null || !map2.containsKey(str)) {
            if ("app_min_version".equals(str) && str2 != null) {
                C2XT c2xt = qpFilterHandler;
                if (c2xt == null) {
                    return 2;
                }
                C51V c51v = c2xt.A00;
                if (c51v == null) {
                    c51v = new C51V();
                    c2xt.A00 = c51v;
                }
                if (c51v.compare(BuildConfig.VERSION_NAME, str2) < 0) {
                    return 2;
                }
            } else if ("app_max_version".equals(str) && str2 != null) {
                C2XT c2xt2 = qpFilterHandler;
                if (c2xt2 == null) {
                    return 2;
                }
                C51V c51v2 = c2xt2.A00;
                if (c51v2 == null) {
                    c51v2 = new C51V();
                    c2xt2.A00 = c51v2;
                }
                if (c51v2.compare(BuildConfig.VERSION_NAME, str2) > 0) {
                    return 2;
                }
            } else {
                if (!"push_enabled".equals(str) || bool == null) {
                    return 0;
                }
                if (qpFilterHandler == null) {
                    return 2;
                }
                zBooleanValue = bool.booleanValue();
                zAreNotificationsEnabled = new C55322dd(AppContext.A01()).A00.areNotificationsEnabled();
            }
        }
        Map map3 = externalFilters;
        if (map3 == null || (c4ed = (C4ED) map3.get(str)) == null) {
            return 2;
        }
        zAreNotificationsEnabled = c4ed.A01(bool, l, str2, map);
        return zAreNotificationsEnabled == zBooleanValue ? 1 : 2;
    }

    public static final native void nativeInitialize();
}
