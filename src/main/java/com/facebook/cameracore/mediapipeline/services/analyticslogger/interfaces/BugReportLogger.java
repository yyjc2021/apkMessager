package com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces;

import com.facebook.jni.HybridData;
import p000X.C0RU;

/* loaded from: classes5.dex */
public abstract class BugReportLogger {
    public HybridData mHybridData;

    public BugReportLogger() {
        throw C0RU.createAndThrow();
    }

    public abstract void logEvent(String str, boolean z);
}
