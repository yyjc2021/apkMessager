package com.facebook.cameracore.mediapipeline.services.externalasset;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.jni.HybridData;
import p000X.C51694OyM;

/* loaded from: classes10.dex */
public class ExternalAssetProviderConfigurationHybrid extends ServiceConfiguration {
    public final C51694OyM mConfiguration;

    public ExternalAssetProviderConfigurationHybrid(C51694OyM c51694OyM) {
        this.mConfiguration = c51694OyM;
        this.mHybridData = initHybrid(c51694OyM.A00);
    }

    public static native HybridData initHybrid(ExternalAssetLocalDataSource externalAssetLocalDataSource);

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration
    public void destroy() {
        super.destroy();
    }
}
