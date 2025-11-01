package com.facebook.cameracore.mediapipeline.dataproviders.location.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47681MmR;
import p000X.C53710QYr;

/* loaded from: classes9.dex */
public class LocationDataProviderModule extends ServiceModule {
    static {
        C20050pB.loadLibrary("locationdataprovider");
    }

    public LocationDataProviderModule() {
        this.mHybridData = initHybrid();
    }

    public static native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        C47681MmR c47681MmR;
        if (c53710QYr == null || (c47681MmR = c53710QYr.A03) == null) {
            return null;
        }
        return new LocationDataProviderConfigurationHybrid(c47681MmR);
    }
}
