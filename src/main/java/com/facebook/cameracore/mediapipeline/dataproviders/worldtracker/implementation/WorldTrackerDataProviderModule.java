package com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.WorldTrackingDataProviderDelegateWrapper;
import com.facebook.jni.HybridData;
import p000X.AbstractC53490QJx;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C52949PwB;
import p000X.C52950PwC;
import p000X.C53710QYr;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class WorldTrackerDataProviderModule extends ServiceModule {
    public static final C52950PwC Companion = new C52950PwC();

    static {
        C20050pB.loadLibrary("worldtrackerdataprovider");
    }

    public WorldTrackerDataProviderModule() {
        this.mHybridData = initHybrid();
    }

    private final native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        AbstractC53490QJx abstractC53490QJx;
        if (c53710QYr == null || (abstractC53490QJx = c53710QYr.A04) == null) {
            return null;
        }
        C52949PwB c52949PwB = WorldTrackerDataProviderConfigurationHybrid.Companion;
        int i = abstractC53490QJx.A01;
        int i2 = abstractC53490QJx.A02;
        DeviceConfig deviceConfig = abstractC53490QJx.A03;
        C24750yX.A0C(deviceConfig);
        WorldTrackingDataProviderDelegateWrapper worldTrackingDataProviderDelegateWrapper = abstractC53490QJx.A04;
        C24750yX.A0C(worldTrackingDataProviderDelegateWrapper);
        String str = abstractC53490QJx.A00;
        C24750yX.A0C(str);
        HybridData hybridDataInitHybrid = WorldTrackerDataProviderConfigurationHybrid.initHybrid(i, i2, false, true, 0, deviceConfig, worldTrackingDataProviderDelegateWrapper, str, false);
        C24750yX.A0F(hybridDataInitHybrid);
        WorldTrackerDataProviderConfigurationHybrid worldTrackerDataProviderConfigurationHybrid = new WorldTrackerDataProviderConfigurationHybrid(hybridDataInitHybrid);
        worldTrackerDataProviderConfigurationHybrid.configuration = abstractC53490QJx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return worldTrackerDataProviderConfigurationHybrid;
    }
}
