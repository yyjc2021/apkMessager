package com.facebook.cameracore.mediapipeline.dataproviders.location.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationDataProvider;
import com.facebook.jni.HybridData;
import p000X.C47681MmR;

/* loaded from: classes9.dex */
public class LocationDataProviderConfigurationHybrid extends ServiceConfiguration {
    public final C47681MmR mConfiguration;

    public LocationDataProviderConfigurationHybrid(C47681MmR c47681MmR) {
        this.mHybridData = initHybrid();
        this.mConfiguration = c47681MmR;
    }

    private LocationDataProvider createLocationDataProvider() {
        LocationDataProviderImpl locationDataProviderImpl = new LocationDataProviderImpl();
        this.mConfiguration.A00 = locationDataProviderImpl;
        return locationDataProviderImpl;
    }

    private native HybridData initHybrid();
}
