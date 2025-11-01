package com.facebook.cameracore.mediapipeline.services.externalvideostreams;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.services.externalvideostreamsdelegate.ExternalVideoStreamsDelegateManager;
import com.facebook.jni.HybridData;
import p000X.AbstractC51681Oy8;
import p000X.C52954PwG;

/* loaded from: classes10.dex */
public abstract class ExternalVideoStreamsServiceConfigurationHybrid extends ServiceConfiguration {
    public static final C52954PwG Companion = new C52954PwG();
    public final AbstractC51681Oy8 serviceConfiguration;

    public static final native HybridData initHybrid(ExternalVideoStreamsDelegateManager externalVideoStreamsDelegateManager);
}
