package com.instagram.common.cache.base;

import com.facebook.jni.HybridData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C33496FqZ;
import p000X.FK0;

/* loaded from: classes7.dex */
public final class CacheKeyGenerator {
    public static final C33496FqZ Companion = new C33496FqZ();
    public final HybridData mHybridData;
    public final FK0 userSession;

    public CacheKeyGenerator(FK0 fk0) {
        this.userSession = fk0;
        C20050pB.loadLibrary("cache_key_generator_jni");
        this.mHybridData = initHybrid();
    }

    public static final CacheKeyGenerator getInstance(FK0 fk0) {
        C24750yX.A0G(fk0, 0);
        throw AnonymousClass001.A0R("getScopedClass");
    }

    private final native HybridData initHybrid();

    public final native void enableLogging();

    public final native String generateKey(String str, String str2, String str3);

    public final FK0 getUserSession() {
        return null;
    }

    public final native void initializeKeyGenerator(String str);

    public final native boolean isInitialized();

    public /* synthetic */ CacheKeyGenerator(FK0 fk0, DefaultConstructorMarker defaultConstructorMarker) {
        this(fk0);
    }
}
