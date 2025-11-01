package com.facebook.cameracore.mediapipeline.services.multipeer.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C48619NCr;
import p000X.C51688OyF;
import p000X.C52959PwL;
import p000X.C53710QYr;
import p000X.Rk0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class MultipeerServiceModule extends ServiceModule {
    public static final C52959PwL Companion = new C52959PwL();

    static {
        C20050pB.loadLibrary("multipeerservice");
    }

    public MultipeerServiceModule() {
        this.mHybridData = initHybrid();
    }

    public static final native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        if (c53710QYr == null) {
            return null;
        }
        C48619NCr c48619NCr = C51688OyF.A01;
        if (!c53710QYr.A08.containsKey(c48619NCr)) {
            return null;
        }
        C51688OyF c51688OyF = (C51688OyF) c53710QYr.A01(c48619NCr);
        C24750yX.A0G(c51688OyF, 1);
        Rk0 rk0 = c51688OyF.A00;
        MultipeerServiceDelegateBridge multipeerServiceDelegateBridge = new MultipeerServiceDelegateBridge();
        multipeerServiceDelegateBridge.delegate = rk0;
        MultipeerServiceConfigurationHybrid multipeerServiceConfigurationHybrid = new MultipeerServiceConfigurationHybrid(MultipeerServiceConfigurationHybrid.initHybrid(multipeerServiceDelegateBridge));
        multipeerServiceConfigurationHybrid.configuration = c51688OyF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return multipeerServiceConfigurationHybrid;
    }
}
