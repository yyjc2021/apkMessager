package com.facebook.mobileconfig;

import com.facebook.jni.HybridData;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class MobileConfigCrashReportUtils {
    public static MobileConfigCrashReportUtils sInstance;
    public final HybridData mHybridData = initHybrid();

    public static native HybridData initHybrid();

    public native void addCanaryData(String str, String str2);

    public native void clear();

    public native long count();

    public native Map getAllCanaryData();

    public native Map getAllLastFetchTimestamps();

    public native void setUpdateListener(MobileConfigCanaryChangeListener mobileConfigCanaryChangeListener);

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public static synchronized MobileConfigCrashReportUtils getInstance() {
        MobileConfigCrashReportUtils mobileConfigCrashReportUtils;
        mobileConfigCrashReportUtils = sInstance;
        if (mobileConfigCrashReportUtils == null) {
            mobileConfigCrashReportUtils = new MobileConfigCrashReportUtils();
            sInstance = mobileConfigCrashReportUtils;
        }
        return mobileConfigCrashReportUtils;
    }

    public String getSerializedCanaryData() {
        Map allCanaryData = getAllCanaryData();
        StringBuilder sb = new StringBuilder((allCanaryData.size() * 100) + 50);
        sb.append("[");
        boolean z = true;
        for (Map.Entry entry : allCanaryData.entrySet()) {
            if (!z) {
                sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sb.append("\"");
            sb.append((String) entry.getKey());
            sb.append("\"");
            z = false;
        }
        sb.append("]");
        return sb.toString();
    }
}
