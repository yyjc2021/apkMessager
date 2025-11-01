package com.facebook.papaya.p085fb.client.executor.analytics.genericwithdataloading;

import com.facebook.jni.HybridClassBase;
import java.util.Map;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class GenericAnalyticsDatasetFactory extends HybridClassBase {
    public GenericAnalyticsDatasetFactory() {
    }

    private final native void initHybrid(boolean z, Map map, String str, String str2, boolean z2);

    public GenericAnalyticsDatasetFactory(boolean z, Map map, String str, String str2, boolean z2) {
        C24750yX.A0G(str2, 4);
        C20050pB.loadLibrary("papaya-fb-fa-generic-executor-dataloading");
        initHybrid(z, map, str, str2, z2);
    }
}
