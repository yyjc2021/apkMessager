package com.facebook.maps.nativegk;

import p000X.C20050pB;

/* loaded from: classes10.dex */
public final class GKToggleList {
    public static final GKToggleList INSTANCE = new GKToggleList();

    static {
        C20050pB.loadLibrary("gktogglelist");
    }

    public static final native void setThreadPriorityValueForAndroidThreadPriorityExperiment(int i);

    public static final native void useFbCache(boolean z);
}
