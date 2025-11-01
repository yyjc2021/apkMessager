package com.facebook.abtest.p003qe.cache;

import com.google.common.collect.MapMakerInternalMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import p000X.C41431rY;

/* loaded from: classes4.dex */
public final class QuickExperimentMemoryCacheObserverManager {
    public boolean A00;
    public boolean A01;
    public final Map A02;

    @NeverInline
    public QuickExperimentMemoryCacheObserverManager() {
        C41431rY c41431rY = new C41431rY();
        c41431rY.A01(MapMakerInternalMap.Strength.A01);
        this.A02 = c41431rY.A00();
        this.A00 = false;
        this.A01 = false;
    }
}
