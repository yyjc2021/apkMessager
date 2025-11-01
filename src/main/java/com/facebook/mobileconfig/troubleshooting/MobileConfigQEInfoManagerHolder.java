package com.facebook.mobileconfig.troubleshooting;

import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import p000X.AbstractC10760Rg;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C57656Ssd;
import p000X.C58989TgM;

/* loaded from: classes11.dex */
public final class MobileConfigQEInfoManagerHolder {
    public static final C57656Ssd Companion = new C57656Ssd();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfigtroubleshooting-jni");
    }

    public MobileConfigQEInfoManagerHolder(MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl) {
        this.mHybridData = initHybrid(mobileConfigManagerHolderImpl);
    }

    private final String fetchQEInfoSynchronously(MobileConfigQEInfoQueryParamsHolder mobileConfigQEInfoQueryParamsHolder, String str, String str2) {
        boolean z;
        boolean z2;
        C58989TgM c58989TgM = new C58989TgM();
        getQEInfo(mobileConfigQEInfoQueryParamsHolder, c58989TgM, str, str2);
        try {
            synchronized (c58989TgM) {
                long jCurrentTimeMillis = System.currentTimeMillis() + 20000;
                while (!c58989TgM.A01 && jCurrentTimeMillis > System.currentTimeMillis()) {
                    c58989TgM.wait(20000L);
                }
            }
            synchronized (c58989TgM) {
                z = c58989TgM.A01;
            }
            if (!z) {
                C18960nH.A0E("MobileConfigTroubleShooting", "Timed out fetching QE info");
                return null;
            }
            synchronized (c58989TgM) {
                z2 = c58989TgM.A02;
            }
            synchronized (c58989TgM) {
                if (z2) {
                    return c58989TgM.A00;
                }
                C18960nH.A0N("MobileConfigTroubleShooting", "Failed to fetch QE info: %s", c58989TgM.A00);
                return null;
            }
        } catch (InterruptedException e) {
            C18960nH.A0H("MobileConfigTroubleShooting", "QE info fetch failed: interrupted", e);
            return null;
        }
    }

    public static final native HybridData initHybrid(MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl);

    public final String fetchExperimentInfo(String str, String str2) {
        MobileConfigQEInfoQueryParamsHolder mobileConfigQEInfoQueryParamsHolder = new MobileConfigQEInfoQueryParamsHolder();
        mobileConfigQEInfoQueryParamsHolder.setUniverseRegex(AbstractC10760Rg.A0O(str, '^', '$'));
        mobileConfigQEInfoQueryParamsHolder.setExperimentName(str2);
        mobileConfigQEInfoQueryParamsHolder.withUniverseParams(false);
        mobileConfigQEInfoQueryParamsHolder.withCurrentExperimentGroup(true);
        mobileConfigQEInfoQueryParamsHolder.withExperiments(true);
        mobileConfigQEInfoQueryParamsHolder.withParams(true);
        mobileConfigQEInfoQueryParamsHolder.withGroupParams(true);
        mobileConfigQEInfoQueryParamsHolder.withGroups(true);
        mobileConfigQEInfoQueryParamsHolder.withGatekeepers(false);
        return fetchQEInfoSynchronously(mobileConfigQEInfoQueryParamsHolder, "", "");
    }

    public final String fetchSearchInfo() {
        MobileConfigQEInfoQueryParamsHolder mobileConfigQEInfoQueryParamsHolder = new MobileConfigQEInfoQueryParamsHolder();
        mobileConfigQEInfoQueryParamsHolder.withCurrentExperimentGroup(false);
        mobileConfigQEInfoQueryParamsHolder.withParams(false);
        mobileConfigQEInfoQueryParamsHolder.withExperiments(false);
        mobileConfigQEInfoQueryParamsHolder.withGroupParams(false);
        mobileConfigQEInfoQueryParamsHolder.withGroups(false);
        mobileConfigQEInfoQueryParamsHolder.withGatekeepers(true);
        return fetchQEInfoSynchronously(mobileConfigQEInfoQueryParamsHolder, "", "");
    }

    public final String fetchUniverseInfo(String str) {
        MobileConfigQEInfoQueryParamsHolder mobileConfigQEInfoQueryParamsHolder = new MobileConfigQEInfoQueryParamsHolder();
        mobileConfigQEInfoQueryParamsHolder.setUniverseRegex(AbstractC10760Rg.A0O(str, '^', '$'));
        mobileConfigQEInfoQueryParamsHolder.withUniverseParams(true);
        mobileConfigQEInfoQueryParamsHolder.withCurrentExperimentGroup(true);
        mobileConfigQEInfoQueryParamsHolder.withExperiments(true);
        mobileConfigQEInfoQueryParamsHolder.withParams(false);
        mobileConfigQEInfoQueryParamsHolder.withGroupParams(false);
        mobileConfigQEInfoQueryParamsHolder.withGroups(false);
        mobileConfigQEInfoQueryParamsHolder.withGatekeepers(false);
        return fetchQEInfoSynchronously(mobileConfigQEInfoQueryParamsHolder, "", "");
    }

    public final String fetchUniverseInfoForParam(String str, String str2) {
        MobileConfigQEInfoQueryParamsHolder mobileConfigQEInfoQueryParamsHolder = new MobileConfigQEInfoQueryParamsHolder();
        mobileConfigQEInfoQueryParamsHolder.withUniverseParams(false);
        mobileConfigQEInfoQueryParamsHolder.withGatekeepers(false);
        mobileConfigQEInfoQueryParamsHolder.withCurrentExperimentGroup(false);
        mobileConfigQEInfoQueryParamsHolder.withExperiments(false);
        mobileConfigQEInfoQueryParamsHolder.withParams(false);
        mobileConfigQEInfoQueryParamsHolder.withGroupParams(false);
        mobileConfigQEInfoQueryParamsHolder.withGroups(false);
        return fetchQEInfoSynchronously(mobileConfigQEInfoQueryParamsHolder, str, str2);
    }

    public final native boolean getQEInfo(MobileConfigQEInfoQueryParamsHolder mobileConfigQEInfoQueryParamsHolder, MobileConfigResponseCallback mobileConfigResponseCallback, String str, String str2);

    public final native String getRNQEInfo();

    public final native boolean hasRefreshedQEInfo();
}
