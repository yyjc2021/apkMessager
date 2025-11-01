package com.facebook.graphservice.nativeconfigloader;

import p000X.C17950lL;

/* loaded from: classes2.dex */
public final class GraphServiceNativeConfigLoader {
    public static final GraphServiceNativeConfigLoader INSTANCE = new GraphServiceNativeConfigLoader();

    static {
        C17950lL.loadLibrary("graphservice-jni-nativeconfigloader");
    }

    public static final native void loadNativeConfigs();
}
