package com.facebook.ppml.enigma;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C103054rl;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class EnigmaSQLite {
    public static final C103054rl Companion = new C103054rl();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("enigma");
    }

    public EnigmaSQLite(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native EnigmaSQLite create(String str, int i);

    private final native AttributionAccuracy getAttributionAccuracy0();

    private final native AttributionAccuracy getAttributionAccuracy1(int i);

    private final native List getInstallReferrerEvent0(String str, long j, long j2);

    private final native List getInstallReferrerEvent1(String str, long j, long j2, int i);

    private final native List getInstallReferrerEventV20(String str, long j, long j2);

    private final native List getInstallReferrerEventV21(String str, long j, long j2, int i);

    private final native List getInstallReferrerEventV30(String str, long j, long j2, String str2);

    private final native List getInstallReferrerEventV31(String str, long j, long j2, String str2, int i);

    public static final native HybridData initHybrid0(String str, int i);

    private final native boolean insertInstallReferrerEvent0(String str, int i, String str2, long j);

    private final native boolean insertInstallReferrerEvent1(String str, int i, String str2, long j, int i2);

    private final native boolean insertInstallReferrerEventV20(String str, int i, String str2, long j, String str3);

    private final native boolean insertInstallReferrerEventV21(String str, int i, String str2, long j, String str3, int i2);

    private final native int runAttribution0(long j);

    private final native int runAttribution1(long j, int i);

    private final native int runFAMAttributionV20(long j);

    private final native int runFAMAttributionV21(long j, int i);

    private final native int runFAMAttributionV2MultiWindow0();

    private final native int runFAMAttributionV2MultiWindow1(int i);

    public final native String basePath();

    public final native List calcOffsiteFeatures(long j, int i, int i2, int i3, long j2);

    public final native List calcOffsiteUserAdFeatures(long j, int i, long j2);

    public final native List calcOffsiteUserAdFeaturesWithGuard(long j, int i, long j2);

    public final native List calcOffsiteUserFeatures(long j, int i, int i2, int i3, long j2);

    public final native List calcOffsiteUserFeaturesWithGuard(long j, int i, int i2, int i3, long j2);

    public final native List getAllAdEvents();

    public final native List getAllFAMAdEventsV2();

    public final native List getAllOffsiteEvents();

    public final native List getAllOnsiteActivities();

    public final native List getAttrWindowV2();

    public final native long getAttributedAdEventCount();

    public final native List getAttributedAdEvents();

    public final native int getCurrentDBVersion();

    public final native List getFAMAttributedAdEvents(int i);

    public final native List getFAMAttributedAdEventsV2(int i);

    public final native List getFAMFeatures(long j, int i);

    public final native FamFeature getFAMFeaturesV2(long j, String str, int i);

    public final native List getFAMOnsiteFeatures(long j, int i);

    public final native long getLatestCohortOffsiteEventTimestamp();

    public final native long getLatestGeckoEventTimestamp();

    public final native List getOffsiteEventStatsBySource();

    public final native List getOffsiteEvents(int i, long j);

    public final native List getOffsiteFeatures(long j, int i);

    public final native List getOnsiteFeatures(long j, long j2);

    public final native int getWCAEligibleEntryCount(String str);

    public final native boolean hasInstallEvent(String str, long j);

    public final native boolean insertAdEvent(String str, int i, long j, int i2, int i3, int i4, String str2, long j2, List list);

    public final native boolean insertFAMAdEvent(long j, int i, String str, String str2, long j2, List list);

    public final native boolean insertFAMAdEventV2(long j, int i, String str, String str2, String str3, long j2, long j3, String str4);

    public final boolean insertInstallReferrerEventV2(String str, int i, String str2, long j, String str3, int i2) {
        return insertInstallReferrerEventV21(str, 2, str2, j, str3, 1);
    }

    public final native boolean insertOffsiteEvent(String str, int i, String str2, String str3, double d, String str4, long j, long j2);

    public final native boolean insertOffsiteFeatures(long j, int i, long j2, List list);

    public final native boolean insertOffsiteFeaturesV2(long j, String str, int i, String str2, long j2);

    public final native boolean insertOffsiteUserAdFeatures(long j, int i, long j2);

    public final native boolean insertOffsiteUserFeatures(long j, int i, int i2, int i3, long j2);

    public final native boolean insertOnsiteActivity(long j, int i, long j2, String str);

    public final native boolean insertOnsiteActivityDEPRECATED(long j, int i, long j2);

    public final native boolean purge(long j);

    public final native boolean purgeCohortOffsiteEvent();

    public final native boolean purgeInstallReferrer(long j, long j2);

    public final native boolean purgeInstallReferrerV2(long j, long j2);

    public final native boolean purgeInstallReferrerV3(long j, long j2, long j3);

    public final native void upgradeDBFromV2ToV3();
}
