package com.facebook.cameracore.mediapipeline.dataproviders.platformevents.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.jni.HybridData;
import p000X.C51698OyQ;
import p000X.C52948PwA;

/* loaded from: classes10.dex */
public final class PlatformEventsDataProviderConfigurationHybrid extends ServiceConfiguration {
    public static final C52948PwA Companion = new C52948PwA();
    public C51698OyQ configuration;
    public PlatformEventsServiceObjectsWrapper objectsWrapper;

    public static final native HybridData initHybrid(PlatformEventsServiceObjectsWrapper platformEventsServiceObjectsWrapper);
}
