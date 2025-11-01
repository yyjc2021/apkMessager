package com.facebook.cameracore.mediapipeline.services.audio.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C207839te;
import p000X.C53710QYr;

/* loaded from: classes10.dex */
public class AudioServiceModule extends ServiceModule {
    static {
        C20050pB.loadLibrary("audiographservice");
    }

    public AudioServiceModule() {
        this.mHybridData = initHybrid();
    }

    public static native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        C207839te c207839te;
        if (c53710QYr == null || (c207839te = c53710QYr.A06) == null) {
            return null;
        }
        return new AudioServiceConfigurationHybrid(c207839te);
    }
}
