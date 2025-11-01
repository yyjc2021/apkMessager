package com.facebook.papaya.mldw;

import com.facebook.jni.HybridData;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public final class Event {
    public static final Event $redex_init_class = null;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("papaya-mldw");
    }

    @NeverInline
    public Event(long j, ImmutableMap immutableMap) {
        this.mHybridData = initHybrid(j, immutableMap);
    }

    public static native HybridData initHybrid(long j, Map map);
}
