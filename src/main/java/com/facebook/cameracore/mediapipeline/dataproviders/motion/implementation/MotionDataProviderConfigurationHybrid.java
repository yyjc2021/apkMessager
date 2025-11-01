package com.facebook.cameracore.mediapipeline.dataproviders.motion.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.jni.HybridData;
import p000X.C51692OyK;

/* loaded from: classes10.dex */
public class MotionDataProviderConfigurationHybrid extends ServiceConfiguration {
    public final C51692OyK mConfiguration;
    public final MotionDataSourceWrapper mMotionDataSourceWrapper;

    public MotionDataProviderConfigurationHybrid(C51692OyK c51692OyK) {
        this.mConfiguration = c51692OyK;
        MotionDataSourceWrapper motionDataSourceWrapper = new MotionDataSourceWrapper(c51692OyK.A00);
        this.mMotionDataSourceWrapper = motionDataSourceWrapper;
        this.mHybridData = initHybrid(motionDataSourceWrapper);
    }

    public static native HybridData initHybrid(MotionDataSourceWrapper motionDataSourceWrapper);

    public MotionDataSourceWrapper getDataSource() {
        return this.mMotionDataSourceWrapper;
    }
}
