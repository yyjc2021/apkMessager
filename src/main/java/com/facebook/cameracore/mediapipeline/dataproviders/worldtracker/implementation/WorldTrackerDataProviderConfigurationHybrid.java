package com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.WorldTrackingDataProviderDelegateWrapper;
import com.facebook.jni.HybridData;
import p000X.AbstractC53490QJx;
import p000X.C20050pB;
import p000X.C52949PwB;

/* loaded from: classes10.dex */
public final class WorldTrackerDataProviderConfigurationHybrid extends ServiceConfiguration {
    public static final C52949PwB Companion = new C52949PwB();
    public AbstractC53490QJx configuration;

    static {
        C20050pB.loadLibrary("worldtrackerdataprovider");
    }

    public static final native HybridData initHybrid(int i, int i2, boolean z, boolean z2, int i3, DeviceConfig deviceConfig, WorldTrackingDataProviderDelegateWrapper worldTrackingDataProviderDelegateWrapper, String str, boolean z3);
}
