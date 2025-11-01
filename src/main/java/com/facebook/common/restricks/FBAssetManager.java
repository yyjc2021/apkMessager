package com.facebook.common.restricks;

import android.content.res.AssetManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class FBAssetManager {
    public static final FBAssetManager INSTANCE = new FBAssetManager();
    public static ConcurrentLinkedQueue loadedResources;
    public static boolean resourceCoverageEnabled;
    public static AssetManager targetAssetManager;

    static {
        try {
            C20050pB.loadLibrary("restricks");
            initJNIProxy();
        } catch (Throwable th) {
            C18960nH.A0J("FBAssetManager", "Error initializing FBAssetManager", th);
        }
        loadedResources = new ConcurrentLinkedQueue();
        resourceCoverageEnabled = false;
    }

    public static final native void initColorResourceInterceptionProxies();

    public static final native void initJNIProxy();

    public static final native void initLoadResourceValueProxy();

    public static final native void initResourceCoverage();

    public static final int interceptLoadedColorValue(int i, int i2) {
        return i2;
    }

    public static final void onAssetLoaded(String str) {
        loadedResources.add(str);
    }

    public static final void onResourceValueLoaded(Object obj, int i) {
        if (C24750yX.areEqual(obj, targetAssetManager)) {
            C18960nH.A0G("FBAssetManager", "No loadResourceValueListener is available in onResourceValueLoaded");
        }
    }
}
