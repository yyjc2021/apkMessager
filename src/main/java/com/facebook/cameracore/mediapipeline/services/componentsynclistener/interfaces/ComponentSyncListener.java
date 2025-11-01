package com.facebook.cameracore.mediapipeline.services.componentsynclistener.interfaces;

import com.facebook.jni.HybridData;
import p000X.C0RU;

/* loaded from: classes5.dex */
public abstract class ComponentSyncListener {
    public HybridData mHybridData;

    public ComponentSyncListener() {
        throw C0RU.createAndThrow();
    }

    public final native void flushLogs();
}
