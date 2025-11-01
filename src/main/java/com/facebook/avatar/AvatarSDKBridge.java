package com.facebook.avatar;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class AvatarSDKBridge {
    public static final AvatarSDKBridge $redex_init_class = null;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("avatarembodiment");
    }

    public AvatarSDKBridge(TigonServiceHolder tigonServiceHolder) {
        C24750yX.A0G(tigonServiceHolder, 1);
        this.mHybridData = initHybrid(tigonServiceHolder);
    }

    public static final native int getAvatarSDKVersion();

    private final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder);

    public final native boolean startOwnAvatarPrefetch(String str, int i);
}
